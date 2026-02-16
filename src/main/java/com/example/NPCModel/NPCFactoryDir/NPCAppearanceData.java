package com.example.NPCModel.NPCFactoryDir;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.NPCModel.NPCtypes.NPCType;

public class NPCAppearanceData {
    private static final List<String> farmerAppearanceList = List.of(
        "Wearing simple and practical farm attire",
        "Clothed in a wide-brimmed hat for sun protection",
        "Adorned with a belt carrying farming tools",
        "Leather boots suitable for working in fields",
        "Covered in a light layer of dirt or mud"
    );

    private static final List<String> scientistAppearanceList = List.of(
        "Clothed in modest and practical attire",
        "Wearing glasses and carrying research notes",
        "Adorned with a pocket protector for pens",
        "A lab coat or scholarly robe",
        "Carrying a small satchel with scientific instruments"
    );

    private static final List<String> workerAppearanceList = List.of(
        "Dressed in sturdy and durable work clothes",
        "Wearing a tool belt with essential equipment",
        "Adorned with a hard hat or head covering",
        "Leather gloves and boots for protection",
        "Covered in a layer of dust or construction materials"
    );

    private static final List<String> healerAppearanceList = List.of(
        "Clothed in comfortable and loose-fitting robes",
        "Wearing a symbol of healing around the neck",
        "Adorned with a headpiece representing the healing profession",
        "Carrying a satchel with medicinal herbs and supplies",
        "A gentle and nurturing presence"
    );

    private static final List<String> banditAppearanceList = List.of(
        "Wearing a worn-out cloak and loose-fitting trousers with a faded shirt underneath",
        "Leather boots and a hooded cloak, blending into the surroundings",
        "Tattered brown robe with a wide-brimmed hat, concealing most of the face",
        "Clothed in dark, loose-fitting attire with a hood pulled low",
        "A mix of stolen garments, displaying a variety of colors and styles"
    );

    private static final List<String> factionsoldierAppearanceList = List.of(
        "Uniform adorned with the emblem of the faction, well-kept and polished",
        "Clothed in a tabard featuring the faction's colors over simple trousers",
        "Wearing a long surcoat with the faction's coat of arms",
        "Leather boots and gloves with subtle faction symbols",
        "Simple tunic and trousers with a distinctive faction insignia"
    );

    private static final List<String> priestAppearanceList = List.of(
        "Clothed in long, ceremonial robes",
        "Wearing a hood or cowl for religious solemnity",
        "Adorned with religious symbols or jewelry",
        "Carrying a holy book or scroll",
        "A calm and serene demeanor"
    );

    private static final List<String> mercenaryAppearanceList = List.of(
        "Practical and durable attire suitable for battle",
        "Clothed in a mix of leather and sturdy fabrics",
        "Wearing a hooded cloak for versatility",
        "A scarf or bandana to cover the lower part of the face",
        "Leather gloves and boots for mobility"
    );

    private static final List<String> elderAppearanceList = List.of(
        "Traditional and modest attire befitting their age",
        "Clothed in long, flowing robes or a simple tunic and cloak",
        "Adorned with accessories passed down through generations",
        "Carrying a staff or walking stick for support",
        "Draped in warm and comfortable fabrics, showing wisdom and experience"
    );

    private static final List<String> scoutAppearanceList = List.of(
        "Wearing earth-toned clothing for camouflage",
        "Clothed in light and breathable fabrics for swift movement",
        "Leather boots and gloves for stealthy operations",
        "Hooded cloak and a scarf for covering the face",
        "Adorned with practical belts and pouches for utility"
    );

    private static final List<String> medicAppearanceList = List.of(
        "White coat and trousers, symbolizing medical profession",
        "Wearing gloves and a medical mask for protection",
        "Carrying a medical bag with visible healing tools",
        "Clothed in a light-blue uniform with a medical symbol",
        "Adorned with a stethoscope around the neck"
    );

    private static final List<String> traderAppearanceList = List.of(
        "Dressed in fine garments, showcasing wealth and prosperity",
        "Wearing a colorful cloak or robe with intricate patterns",
        "Adorned with jewelry from different regions, reflecting diverse trade connections",
        "A well-groomed appearance, emphasizing trustworthiness in business dealings",
        "Carrying a satchel with trade-related documents"
    );

    private static final List<String> commanderAppearanceList = List.of(
        "Wearing a distinguished and well-tailored uniform",
        "Adorned with medals and badges of honor",
        "Clothed in a long, military-style coat",
        "Leather gloves and polished boots",
        "Carrying a decorated sword at the side"
    );

    private static final List<String> childAppearanceList = List.of(
        "Colorful and playful clothing",
        "Wearing a hat adorned with ribbons",
        "Carrying a favorite toy or stuffed animal",
        "Clothed in comfortable and easy-to-move fabrics",
        "A cheerful and innocent expression"
    );

    private static final List<String> artistAppearanceList = List.of(
        "Dressed in vibrant and unconventional clothing",
        "Wearing an apron with splashes of paint",
        "Adorned with jewelry inspired by artistic themes",
        "Carrying a sketchbook or art supplies",
        "A Bohemian-style outfit with expressive accessories"
    );

    private static final List<String> scholarAppearanceList = List.of(
        "Clothed in simple yet elegant academic robes",
        "Wearing glasses and carrying books",
        "Adorned with a pen and notebook",
        "A distinguished and neat appearance",
        "Leather-bound scrolls tucked under the arm"
    );

    private static final List<String> thiefAppearanceList = List.of(
        "Wearing dark, stealthy attire for blending into shadows",
        "Clothed in a hooded cloak with hidden pockets",
        "Adorned with a scarf or mask for concealing identity",
        "Leather gloves and boots for silent movement",
        "A belt with various tools and pouches for quick access"
    );

    private static final List<String> conartistAppearanceList = List.of(
        "Dressed in stylish and deceptive clothing",
        "Wearing a hat or cap to exude charm",
        "Adorned with flashy accessories to distract",
        "Carrying a small, ornate bag for tricks",
        "A charismatic and confident appearance"
    );

    private static final List<String> engineerAppearanceList = List.of(
        "Clothed in practical and utilitarian attire",
        "Wearing protective goggles and gloves",
        "Adorned with tools hanging from a belt",
        "Leather boots for navigating workspaces",
        "A sturdy and functional overall or work apron"
    );


    private final static List<String> armorTypes = List.of(
        "Heavy Plate", "Leather Armor", "Chainmail Armor", "Cloth Robes", "Scale Mail",
        "Plate Mail", "Brigandine", "Ring Mail", "Lamellar Armor", "Splint Armor",
        "Gambeson", "Chain Hauberk", "Hardened Leather", "Padded Armor"
    );
                
    private final static List<String> weaponTypes = List.of(
        "Longsword", "Battleaxe", "Warhammer", "Crossbow", "Longbow",
        "Dagger", "Mace", "Halberd", "Morningstar", "Flail",
        "Spear", "Rapier", "Shortbow", "Poleaxe", "Throwing knives",
        "Sword and Shield", "Two-Handed Sword", "Dual Wielded Daggers", "Pike", "War Scythe",
        "Composite Bow", "War Pick", "Javelin", "Greatsword", "Quarterstaff",
        "Axe and Shield", "Crossbow and Dagger", "Whip", "War Fan", "Boomerang"
    );

    private static final Map<NPCType, List<String>> appearanceMap = new HashMap<>();
    private static final Map<NPCType, List<String>> weaponMap = new HashMap<>();
    private static final Map<NPCType, List<String>> armorMap = new HashMap<>();
    
    static {
        initializeAppearanceMap();
        initializeWeaponMap();
        initializeArmorMap();
    }

    private static void initializeAppearanceMap() {
        appearanceMap.put(NPCType.bandit, banditAppearanceList);
        appearanceMap.put(NPCType.factionsoldier,factionsoldierAppearanceList);
        appearanceMap.put(NPCType.mercenary, mercenaryAppearanceList);
        appearanceMap.put(NPCType.scout, scoutAppearanceList);
        appearanceMap.put(NPCType.medic, medicAppearanceList);
        appearanceMap.put(NPCType.farmer, farmerAppearanceList);
        appearanceMap.put(NPCType.scientist, scientistAppearanceList);
        appearanceMap.put(NPCType.priest, priestAppearanceList);
        appearanceMap.put(NPCType.worker, workerAppearanceList);
        appearanceMap.put(NPCType.healer, healerAppearanceList);
        appearanceMap.put(NPCType.artist, artistAppearanceList);
        appearanceMap.put(NPCType.scholar, scholarAppearanceList);
        appearanceMap.put(NPCType.child, childAppearanceList);
        appearanceMap.put(NPCType.elder, elderAppearanceList); 
        appearanceMap.put(NPCType.trader, traderAppearanceList);  
        appearanceMap.put(NPCType.thief, thiefAppearanceList); 
        appearanceMap.put(NPCType.conartist,conartistAppearanceList );
        appearanceMap.put(NPCType.engineer,engineerAppearanceList );
    }

    private static void initializeWeaponMap() {
        weaponMap.put(NPCType.bandit, weaponTypes);
        weaponMap.put(NPCType.factionsoldier, weaponTypes);
        weaponMap.put(NPCType.mercenary, weaponTypes);
        weaponMap.put(NPCType.scout, weaponTypes);
    }

    private static void initializeArmorMap() {
        armorMap.put(NPCType.medic, armorTypes);
        armorMap.put(NPCType.bandit, armorTypes);
        armorMap.put(NPCType.factionsoldier, armorTypes);
        armorMap.put(NPCType.mercenary, armorTypes);
        armorMap.put(NPCType.scout, armorTypes);
    }

    public static Map<NPCType, List<String>> getWeaponMap(){
        return weaponMap;
    }

    public static Map<NPCType, List<String>> getAppearanceMap(){
        return appearanceMap;
    }

    public static Map<NPCType, List<String>> getArmorMap(){
        return armorMap;
    }

}
