package com.dsu.roomapi;

import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class GearItemRepository {
    private final Map<Long, GearItem> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public GearItemRepository() {
        seedFreestyleGear();
    }

    private void seedFreestyleGear() {
        // Ski Boots (120 Flex)
        save(new GearItem(null, "Dalbello Il Moro 120 Ski Boots", "SKI_BOOTS", new BigDecimal("35.00"), 3, 3));
        save(new GearItem(null, "Dalbello Krypton 120 Ski Boots", "SKI_BOOTS", new BigDecimal("35.00"), 3, 3));
        save(new GearItem(null, "Full Tilt Drop Kick Pro 120 Ski Boots", "SKI_BOOTS", new BigDecimal("35.00"), 3, 3));

        // Freestyle Skis + Bindings (Look & Marker)
        save(new GearItem(null, "Armada ARV 96 Skis + Look Pivot 14 GW Bindings", "SKIS_BINDINGS", new BigDecimal("48.00"), 3, 3));
        save(new GearItem(null, "Faction Prodigy 2 Skis + Marker Griffon 13 ID Bindings", "SKIS_BINDINGS", new BigDecimal("46.00"), 3, 3));
        save(new GearItem(null, "LINE Chronic 94 Skis + Look Pivot 12 GW Bindings", "SKIS_BINDINGS", new BigDecimal("45.00"), 3, 3));

        // Helmets (Giro, Triple 8, Bern)
        save(new GearItem(null, "Giro Ledge FS MIPS Helmet", "HELMETS", new BigDecimal("14.00"), 3, 3));
        save(new GearItem(null, "Triple 8 Certified Sweatsaver Snow Helmet", "HELMETS", new BigDecimal("12.00"), 3, 3));
        save(new GearItem(null, "Bern Watts 2.0 MIPS Snow Helmet", "HELMETS", new BigDecimal("14.00"), 3, 3));

        // Baggy Snow Pants (Trashbagworld, BSRabbit, Capeesh)
        save(new GearItem(null, "Trashbagworld Baggy Cargo Snow Pants", "PANTS", new BigDecimal("22.00"), 3, 3));
        save(new GearItem(null, "BSRabbit Super Wide Cargo Snow Pants", "PANTS", new BigDecimal("24.00"), 3, 3));
        save(new GearItem(null, "Capeesh Baggy Ripstop Cargo Snow Pants", "PANTS", new BigDecimal("22.00"), 3, 3));

        // Tops / Hoodies (Browser Magazine, Drink Butter, Jetskisxyz)
        save(new GearItem(null, "Browser Magazine Heavyweight Park Hoodie", "TOPS", new BigDecimal("18.00"), 3, 3));
        save(new GearItem(null, "Drink Butter Oversized Snow Hoodie", "TOPS", new BigDecimal("18.00"), 3, 3));
        save(new GearItem(null, "Jetskisxyz Technical Fleece Hoodie", "TOPS", new BigDecimal("20.00"), 3, 3));

        // Beanies (Jetskisxyz, Capeesh, Drink Butter)
        save(new GearItem(null, "Jetskisxyz Logo Knit Beanie", "BEANIES", new BigDecimal("8.00"), 3, 3));
        save(new GearItem(null, "Capeesh Cuffless Skully Beanie", "BEANIES", new BigDecimal("8.00"), 3, 3));
        save(new GearItem(null, "Drink Butter Ribbed Watch Beanie", "BEANIES", new BigDecimal("8.00"), 3, 3));
    }

    public List<GearItem> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<GearItem> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public GearItem save(GearItem item) {
        if (item.getId() == null) {
            item.setId(idGenerator.getAndIncrement());
        }
        store.put(item.getId(), item);
        return item;
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}