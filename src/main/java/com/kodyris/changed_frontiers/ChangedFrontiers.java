package com.kodyris.changed_frontiers;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(ChangedFrontiers.MODID)
public class ChangedFrontiers
{
    public static final String MODID = "changed_frontiers";
    public static final Logger LOGGER = LogUtils.getLogger();


    public AdditionalTransfurs(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        modEventBus.addListener(this::commonSetup);
        
        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
    }
    
    private void commonSetup(final FMLCommonSetupEvent event) { }
    
    
    public static ResourceLocation modResource(String path) {
        return ResourceLocation.tryBuild( MODID, path );
    }
    
    public static String modResourceStr(String path) {
        return MODID + ":" + path;
    }
}
