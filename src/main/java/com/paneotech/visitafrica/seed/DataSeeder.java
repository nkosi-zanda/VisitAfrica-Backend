package com.paneotech.visitafrica.seed;

import com.paneotech.visitafrica.entity.*;
import com.paneotech.visitafrica.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    @Bean
    @Profile("!test")
    CommandLineRunner seed(
        UserRepository     userRepo,
        TourRepository     tourRepo,
        ReviewRepository   reviewRepo,
        PasswordEncoder    encoder
    ) {
        return args -> {
            if (userRepo.count() > 0) { log.info("Database already seeded — skipping."); return; }

            log.info("Seeding VisitAfrica database...");

            // ── Operators ─────────────────────────────────────────────────
            User op1 = user("Serengeti Wild Expeditions", "info@serengetiwild.com", "Password1!", User.Role.OPERATOR, encoder);
            User op2 = user("Cape Horizon Tours",         "bookings@capehorizon.co.za","Password1!", User.Role.OPERATOR, encoder);
            User op3 = user("Nile Star Adventures",       "hello@nilestar.eg",        "Password1!", User.Role.OPERATOR, encoder);
            User op4 = user("Zanzibar Blue Horizons",     "info@zanzibarblue.tz",     "Password1!", User.Role.OPERATOR, encoder);
            User op5 = user("Kruger Wilderness",          "safari@krugerwild.co.za",  "Password1!", User.Role.OPERATOR, encoder);

            // Demo traveler
            User traveler = user("Demo Traveler", "demo@visitafrica.com", "Password1!", User.Role.USER, encoder);

            userRepo.saveAll(List.of(op1, op2, op3, op4, op5, traveler));

            // ── Tours ─────────────────────────────────────────────────────
            Tour t1 = tour("7-Day Serengeti Great Migration Safari", "serengeti-migration-7d",
                new BigDecimal("2850"), new BigDecimal("3200"), 7,
                "Serengeti National Park", "Tanzania",
                "Witness one of nature's most spectacular events — the Great Wildebeest Migration across the Serengeti plains.",
                "Safari", "Easy", 8, false,
                List.of("https://images.unsplash.com/photo-1516426122078-c23e76319801?w=1200&q=85",
                        "https://images.unsplash.com/photo-1551009175-15bdf9dcb580?w=1200&q=85"),
                List.of("Great Wildebeest Migration","Big Five","Luxury Tented Camp","Ngorongoro Crater"),
                new BigDecimal("4.9"), 312, true, op1);

            Tour t2 = tour("Cape Town & Winelands 5-Day Experience", "cape-town-winelands-5d",
                new BigDecimal("1450"), null, 5,
                "Cape Town & Western Cape", "South Africa",
                "Discover the crown jewel of South Africa — Table Mountain, world-class wine estates, and vibrant culture.",
                "City Tour", "Easy", 15, true,
                List.of("https://images.unsplash.com/photo-1580060839134-75a5edca2e99?w=1200&q=85"),
                List.of("Table Mountain","Cape Winelands","Boulders Penguins","Cape Point"),
                new BigDecimal("4.7"), 523, true, op2);

            Tour t3 = tour("Zanzibar Beach & Spice Island Holiday", "zanzibar-beach-spice-6d",
                new BigDecimal("1200"), null, 6,
                "Zanzibar Island", "Tanzania",
                "Turquoise lagoons, spice farms, UNESCO Stone Town, and pristine coral reefs.",
                "Beach", "Easy", 10, true,
                List.of("https://images.unsplash.com/photo-1586861635167-e5223aadc9fe?w=1200&q=85"),
                List.of("Stone Town UNESCO","Spice Farm Tour","Dhow Sunset Cruise","Mnemba Snorkeling"),
                new BigDecimal("4.8"), 267, true, op4);

            Tour t4 = tour("Kruger National Park Safari — 4 Days", "kruger-safari-4d",
                new BigDecimal("1890"), null, 4,
                "Kruger National Park", "South Africa",
                "South Africa's flagship game reserve — the Big Five and over 147 mammal species.",
                "Safari", "Easy", 8, true,
                List.of("https://images.unsplash.com/photo-1551009175-15bdf9dcb580?w=1200&q=85"),
                List.of("Big Five Game Drives","Open 4x4 Vehicle","Night Safari","Bush Walk"),
                new BigDecimal("4.9"), 445, true, op5);

            Tour t5 = tour("Kilimanjaro Summit Trek — Machame Route", "kilimanjaro-machame-8d",
                new BigDecimal("3200"), null, 8,
                "Mount Kilimanjaro", "Tanzania",
                "Stand on the roof of Africa at 5,895m via the scenic Machame Route.",
                "Mountain", "Challenging", 8, false,
                List.of("https://images.unsplash.com/photo-1521150932951-303a95503ed3?w=1200&q=85"),
                List.of("Uhuru Peak 5895m","Machame Scenic Route","94% Summit Success","Expert Guides"),
                new BigDecimal("4.9"), 156, true, op1);

            Tour t6 = tour("Egypt Pyramids & Nile Cruise — 10 Days", "egypt-pyramids-nile-10d",
                new BigDecimal("1890"), null, 10,
                "Cairo, Luxor & Aswan", "Egypt",
                "Unlock the mysteries of ancient Egypt from the Great Pyramid to the Valley of the Kings.",
                "Cultural", "Easy", 16, true,
                List.of("https://images.unsplash.com/photo-1539768942893-daf0489e39b9?w=1200&q=85"),
                List.of("Great Pyramid & Sphinx","Valley of the Kings","5-Star Nile Cruise","Karnak Temple"),
                new BigDecimal("4.6"), 378, false, op3);

            Tour t7 = tour("Okavango Delta Mokoro Safari — 5 Days", "okavango-mokoro-5d",
                new BigDecimal("3600"), null, 5,
                "Okavango Delta", "Botswana",
                "Glide silently through the world's largest inland delta on a traditional mokoro.",
                "Wildlife", "Moderate", 6, false,
                List.of("https://images.unsplash.com/photo-1551009175-15bdf9dcb580?w=1200&q=85"),
                List.of("Traditional Mokoro","Walking Safaris","UNESCO World Heritage","Fly-In Camp"),
                new BigDecimal("5.0"), 94, false, op1);

            Tour t8 = tour("Gorilla Trekking Bwindi — 4 Days Uganda", "bwindi-gorilla-4d",
                new BigDecimal("2200"), null, 4,
                "Bwindi Impenetrable Forest", "Uganda",
                "Come face to face with mountain gorillas — half the world's population lives here.",
                "Wildlife", "Challenging", 8, false,
                List.of("https://images.unsplash.com/photo-1547036967-23d11aacaee0?w=1200&q=85"),
                List.of("Gorilla Trekking Permit","1 Hour with Gorillas","Ancient Forest","Batwa Culture"),
                new BigDecimal("4.8"), 189, false, op1);

            tourRepo.saveAll(List.of(t1,t2,t3,t4,t5,t6,t7,t8));

            // ── Reviews ───────────────────────────────────────────────────
            reviewRepo.saveAll(List.of(
                review(t1, traveler, 5, "Absolutely life-changing experience",
                    "The migration crossing at the Mara River was unlike anything I have ever witnessed.",
                    LocalDate.of(2024, 7, 15), true),
                review(t2, traveler, 5, "Cape Town exceeded all expectations",
                    "The wine tasting day in Franschhoek was the highlight — incredible food pairings.",
                    LocalDate.of(2024, 3, 18), true),
                review(t4, traveler, 5, "Saw all Big Five on day one!",
                    "Unbelievable start — lion, elephant, leopard, buffalo, and rhino in the first morning drive.",
                    LocalDate.of(2024, 4, 5), true),
                review(t5, traveler, 5, "Made it to Uhuru Peak!",
                    "I am 54 with no mountaineering experience. The guides' pacing got me to the summit.",
                    LocalDate.of(2024, 8, 12), true),
                review(t3, traveler, 5, "Zanzibar is paradise",
                    "Snorkeling at Mnemba Atoll with sea turtles was extraordinary.",
                    LocalDate.of(2024, 9, 3), true)
            ));

            log.info("Seeded {} tours, {} users, 5 reviews.", 8, 6);
        };
    }

    private static User user(String name, String email, String rawPwd, User.Role role, PasswordEncoder enc) {
        User u = new User();
        u.setName(name); u.setEmail(email);
        u.setPassword(enc.encode(rawPwd));
        u.setRole(role);
        return u;
    }

    private static Tour tour(String title, String slug, BigDecimal price, BigDecimal origPrice,
                              int duration, String location, String country, String desc,
                              String category, String difficulty, int groupSize, boolean instant,
                              List<String> images, List<String> highlights,
                              BigDecimal rating, int reviewCount, boolean featured, User operator) {
        Tour t = new Tour();
        t.setTitle(title); t.setSlug(slug);
        t.setDescription(desc); t.setShortDescription(desc.substring(0, Math.min(desc.length(), 120)));
        t.setPrice(price); t.setOriginalPrice(origPrice);
        t.setCurrency("USD"); t.setDuration(duration); t.setDurationUnit("days");
        t.setLocation(location); t.setCountry(country);
        t.setCategory(category); t.setDifficulty(difficulty);
        t.setGroupSize(groupSize); t.setMinAge(0);
        t.setIsInstantBook(instant); t.setBookingType(instant ? "INSTANT" : "REQUEST_QUOTE");
        t.setImages(images); t.setHighlights(highlights);
        t.setRating(rating); t.setReviewCount(reviewCount);
        t.setFeatured(featured); t.setAvailable(true);
        t.setOperator(operator);
        return t;
    }

    private static Review review(Tour tour, User user, int rating, String title,
                                  String body, LocalDate travelDate, boolean verified) {
        Review r = new Review();
        r.setTour(tour); r.setUser(user);
        r.setRating(rating); r.setTitle(title); r.setBody(body);
        r.setTravelDate(travelDate); r.setVerifiedBooking(verified);
        return r;
    }
}
