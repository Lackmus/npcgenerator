package com.example.NPCModel.NPCFactoryDir;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.NPCModel.NPCtypes.NPCType;

public class NPCTraitData {
     private final static List<String> scoutTraitList = List.of(
        "Agile", "Resourceful", "Observant", "Stealthy",
        "Adventurous", "Quick-thinking", "Survivalist", "Independent", "Perceptive"
    );

    private final static List<String> elderTraitList = List.of(
        "Wise", "Experienced", "Patient", "Respected",
        "Caring", "Reflective", "Knowledgeable", "Advisory", "Grateful"
    );

    private static final List<String> generalTraitList = List.of(
        "Empathetic","Resilient","Compassionate","Open-minded","Optimistic",
        "Confident","Creative","Patient","Adaptable","Altruistic",
        "Arrogant","Envious","Pessimistic","Impulsive","Stubborn",
        "Insecure","Manipulative","Self-centered","Judgmental","Cynical"
    );

    private final static List<String> childTraitList = List.of(
        "Innocent", "Curious", "Playful", "Energetic",
        "Imaginative", "Adventurous", "Caring", "Naive", "Cheerful"
    );
    

    private final static List<String> scholarTraitList = List.of(
        "Knowledgeable", "Curious", "Analytical", "Inquisitive",
        "Logical", "Wise", "Detail-oriented", "Research-oriented", "Intellectual"
    );

    private final static List<String> warriorTraitList = List.of(
        "Disciplined", "Brave", "Strategic", "Tactical", 
        "Resilient", "Adaptable", "Determined", "Honor-bound", "Fearless" 
    );

    private final static List<String> artistTraitList = List.of(
        "Creative", "Passionate", "Expressive", "Imaginative",
        "Adventurous", "Inspired", "Artistic", "Innovative", "Visionary"
    );

    private final static List<String> banditTraitList = List.of(
        "Aggressive", "Deceptive", "Ruthless", "Cunning", "Fearless", 
        "Reckless", "Adaptable", "Resourceful", "Opportunistic", "Quick-witted"
    );
    
    private final static List<String> farmerTraitList = List.of(
        "Hardworking", "Patient", "Connected to Nature", "Resourceful", "Adaptable", 
        "Nurturing", "Persevering", "Optimistic", "Sustainable", "Community-focused"
    );

    private final static List<String> healerTraitList = List.of(
        "Empathetic", "Caring", "Nurturing", "Knowledgeable", "Healing Hands", 
        "Patient", "Compassionate", "Adaptable", "Problem Solver", "Holistic"
    );

    private final static List<String> spriritualTraitList = List.of(
        "Pious", "Compassionate", "Spiritual Leader", "Empathetic", "Wisdom", 
        "Inspirational", "Patient", "Adaptable", "Charitable", "Uplifting"
    );

    private final static List<String> scientistTraitList = List.of(
        "Inquisitive", "Analytical", "Logical", "Detail-oriented", "Curious",
        "Methodical", "Innovative", "Problem Solver", "Open-minded", "Persistent"
    );

    private final static List<String> traderTraitList = List.of(
        "Negotiator", "Resourceful", "Adaptable", "Persuasive", 
        "Networker", "Shrewd", "Energetic", "Charismatic", "Innovative", "Deal-maker"
    );

    private final static List<String> workerTraitList =List.of(
        "Diligent", "Hardworking", "Team Player", "Adaptable", "Dependable",
        "Efficient", "Resourceful", "Loyal", "Persistent", "Problem Solver"
    );

    private static final List<String> thiefTraitList = List.of(
        "Sly", "Stealthy", "Quick-fingered", "Deceptive", "Resourceful",
        "Street-smart", "Cunning", "Adventurous", "Evasive", "Opportunistic"
    );

    private static final List<String> engineerTraitList = List.of(
        "Analytical", "Inventive", "Detail-oriented", "Logical", "Practical",
        "Curious", "Problem-solver", "Precision-focused", "Innovative", "Technical"
    );

    private static final List<String> conartistTraitList = List.of(
        "Charming", "Deceptive", "Persuasive", "Smooth-talker", "Scheming",
        "Manipulative", "Quick-witted", "Confident", "Adaptable", "Artful"
    );

    private final List<String> leaderAttributes = List.of(
        "Exceptional Empathy: Understands others deeply, but prone to emotional burnout.",
        "Unparalleled Negotiation Skills: Excels in diplomacy, but can be indecisive in urgent situations.",
        "Ruthless Pragmatism: Prioritizes practical solutions, but may lack compassion.",
        "Eidetic Memory: Recalls information accurately, but faces mental fatigue and prioritization challenges.",
        "Masterful Delegation: Skillful at task assignment, but risks detachment from day-to-day challenges.",
        "Exceptional Charisma: Easily inspires others, but may foster dependency and overshadow contributions.",
        "Analytical Mindset: Excels at data-driven decisions, but may overlook human and emotional aspects.",
        "Strong Moral Compass: Guided by ethics, but may face inflexibility and conflict in certain situations.",
        "Natural Charmer: Builds rapport easily, but charm may be perceived as insincerity.",
        "Innovative Thinker: Seeks innovative solutions, but may resist proven methods and stability.",
        "Strategic Visionary: Foresees long-term goals with precision, but may overlook immediate concerns.",
        "Adaptive Decision-Maker: Quickly adapts to changing situations, but may struggle with long-term planning.",
        "Eloquent Orator: Communicates persuasively, but may lack substance in their message.",
        "Financial Savvy: Manages resources effectively, but may prioritize financial goals over human considerations.",
        "Team Builder: Fosters strong team dynamics, but may struggle with handling individual conflicts.",
        "Disciplined Executor: Executes plans with precision, but may resist deviating from established strategies.",
        "Tech Innovator: Embraces technological advancements, but may neglect traditional methods.",
        "Environmental Steward: Prioritizes sustainability, but may face challenges in resource-intensive industries.",
        "Crisis Responder: Handles emergencies effectively, but may struggle with routine management.",
        "Holistic Thinker: Considers all aspects of a situation, but may face challenges in prioritizing critical factors."
    );

    private static final Map<NPCType, List<String>> traitMap = new HashMap<>();

    static {
        initializeTraitMap();
    }

    private static void initializeTraitMap() {
        traitMap.put(NPCType.bandit, banditTraitList);
        traitMap.put(NPCType.factionsoldier, warriorTraitList);
        traitMap.put(NPCType.mercenary, warriorTraitList);
        traitMap.put(NPCType.scout, scoutTraitList);
        traitMap.put(NPCType.medic, healerTraitList);
        traitMap.put(NPCType.farmer, farmerTraitList);
        traitMap.put(NPCType.scientist, scientistTraitList);
        traitMap.put(NPCType.priest, spriritualTraitList);
        traitMap.put(NPCType.worker, workerTraitList); 
        traitMap.put(NPCType.healer, healerTraitList);
        traitMap.put(NPCType.artist, artistTraitList);
        traitMap.put(NPCType.scholar, scholarTraitList);
        traitMap.put(NPCType.child, childTraitList);
        traitMap.put(NPCType.elder, elderTraitList);
        traitMap.put(NPCType.trader, traderTraitList);
        traitMap.put(NPCType.thief, thiefTraitList);
        traitMap.put(NPCType.conartist, conartistTraitList);
        traitMap.put(NPCType.engineer,engineerTraitList );
    }

    public static  Map<NPCType, List<String>> getTraitMap(){
        return traitMap;
    }

    public static List<String> getGeneralTraitList(){
        return generalTraitList;
    }

    public static String makeTraits(NPCType type){
        String traits = NPCUtil.getRandomElement("", generalTraitList); 
        traits += ", " + NPCUtil.getRandomElement(traits, traitMap.get(type));
        return traits;
    }

}
