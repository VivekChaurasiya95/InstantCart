package com.bureau.backendconfig.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u000e\u001a\u00020\u0007*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012\u001a\n\u0010\u000e\u001a\u00020\u0013*\u00020\u0014\u001a\n\u0010\u000e\u001a\u00020\u000b*\u00020\u0015\u001a\n\u0010\u000e\u001a\u00020\u0016*\u00020\u0017\u001a\n\u0010\u000e\u001a\u00020\u0018*\u00020\u0019\u001a\n\u0010\u000e\u001a\u00020\u001a*\u00020\u001b\u001a\n\u0010\u000e\u001a\u00020\u001c*\u00020\u001d\u001a\n\u0010\u000e\u001a\u00020\u001e*\u00020\u001f\u001a\n\u0010\u000e\u001a\u00020 *\u00020!\u001a\n\u0010\u000e\u001a\u00020\"*\u00020#\u001a\n\u0010\u000e\u001a\u00020$*\u00020%\u001a\n\u0010\u000e\u001a\u00020&*\u00020'\u001a\n\u0010\u000e\u001a\u00020(*\u00020)\u001a\n\u0010\u000e\u001a\u00020**\u00020+\u001a\n\u0010\u000e\u001a\u00020,*\u00020-\u001a\n\u0010\u000e\u001a\u00020.*\u00020/\u001a\n\u0010\u000e\u001a\u000200*\u000201\u001a\n\u0010\u000e\u001a\u000202*\u000203\u001a\n\u0010\u000e\u001a\u000204*\u000205\u001a\n\u0010\u000e\u001a\u000206*\u000207\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u00068"}, d2 = {"DEFAULT_EVENT_SAMPLE_RATE", "", "PLATFORM_ANDROID", "", "SOURCE_DEFAULT", "SOURCE_REMOTE", "defaultBackendConfig", "Lcom/bureau/backendconfig/models/BackendConfig;", "getDefaultBackendConfig", "()Lcom/bureau/backendconfig/models/BackendConfig;", "defaultFeatureFlags", "Lcom/bureau/backendconfig/models/FeatureFlags;", "getDefaultFeatureFlags", "()Lcom/bureau/backendconfig/models/FeatureFlags;", "toDomain", "Lcom/bureau/backendconfig/models/BackendConfigDto;", "source", "epochExpiryTimeSeconds", "", "Lcom/bureau/backendconfig/models/Cdri;", "Lcom/bureau/backendconfig/models/CdriDto;", "Lcom/bureau/backendconfig/models/FeatureFlagsDto;", "Lcom/bureau/backendconfig/models/Gpu;", "Lcom/bureau/backendconfig/models/GpuDto;", "Lcom/bureau/backendconfig/models/Iadce;", "Lcom/bureau/backendconfig/models/IadceDto;", "Lcom/bureau/backendconfig/models/Ialdce;", "Lcom/bureau/backendconfig/models/IaldceDto;", "Lcom/bureau/backendconfig/models/Ibe;", "Lcom/bureau/backendconfig/models/IbeDto;", "Lcom/bureau/backendconfig/models/Igdce;", "Lcom/bureau/backendconfig/models/IgdceDto;", "Lcom/bureau/backendconfig/models/Igfpid;", "Lcom/bureau/backendconfig/models/IgfpidDto;", "Lcom/bureau/backendconfig/models/Imldth;", "Lcom/bureau/backendconfig/models/ImldthDto;", "Lcom/bureau/backendconfig/models/ItsH;", "Lcom/bureau/backendconfig/models/ItsHDto;", "Lcom/bureau/backendconfig/models/Ixbp;", "Lcom/bureau/backendconfig/models/IxbpDto;", "Lcom/bureau/backendconfig/models/M;", "Lcom/bureau/backendconfig/models/MDto;", "Lcom/bureau/backendconfig/models/Msp;", "Lcom/bureau/backendconfig/models/MspDto;", "Lcom/bureau/backendconfig/models/Ntz;", "Lcom/bureau/backendconfig/models/NtzDto;", "Lcom/bureau/backendconfig/models/Sa;", "Lcom/bureau/backendconfig/models/SaDto;", "Lcom/bureau/backendconfig/models/Sc;", "Lcom/bureau/backendconfig/models/ScDto;", "Lcom/bureau/backendconfig/models/Skist;", "Lcom/bureau/backendconfig/models/SkistDto;", "Lcom/bureau/backendconfig/models/Sks;", "Lcom/bureau/backendconfig/models/SksDto;", "Lcom/bureau/backendconfig/models/Spr;", "Lcom/bureau/backendconfig/models/SprDto;", "backendconfig_release"}, k = 2, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BackendConfigKt {
    public static final int DEFAULT_EVENT_SAMPLE_RATE = 30;

    @NotNull
    public static final String PLATFORM_ANDROID = "android";

    @NotNull
    public static final String SOURCE_DEFAULT = "default";

    @NotNull
    public static final String SOURCE_REMOTE = "remote";

    @NotNull
    private static final FeatureFlags defaultFeatureFlags = new FeatureFlags(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);

    @NotNull
    private static final BackendConfig defaultBackendConfig = new BackendConfig(0, null, 0, null, 0, 31, null);

    @NotNull
    public static final BackendConfig getDefaultBackendConfig() {
        return defaultBackendConfig;
    }

    @NotNull
    public static final FeatureFlags getDefaultFeatureFlags() {
        return defaultFeatureFlags;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @org.jetbrains.annotations.NotNull
    public static final com.bureau.backendconfig.models.FeatureFlags toDomain(@org.jetbrains.annotations.NotNull com.bureau.backendconfig.models.FeatureFlagsDto r20) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bureau.backendconfig.models.BackendConfigKt.toDomain(com.bureau.backendconfig.models.FeatureFlagsDto):com.bureau.backendconfig.models.FeatureFlags");
    }

    @NotNull
    public static final Cdri toDomain(@NotNull CdriDto cdriDto) {
        cdriDto.getClass();
        Boolean enabled = cdriDto.getEnabled();
        return new Cdri(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Gpu toDomain(@NotNull GpuDto gpuDto) {
        gpuDto.getClass();
        Boolean enabled = gpuDto.getEnabled();
        return new Gpu(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Iadce toDomain(@NotNull IadceDto iadceDto) {
        iadceDto.getClass();
        Boolean enabled = iadceDto.getEnabled();
        return new Iadce(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Ialdce toDomain(@NotNull IaldceDto ialdceDto) {
        ialdceDto.getClass();
        Boolean enabled = ialdceDto.getEnabled();
        return new Ialdce(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Ibe toDomain(@NotNull IbeDto ibeDto) {
        ibeDto.getClass();
        Boolean enabled = ibeDto.getEnabled();
        return new Ibe(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Igdce toDomain(@NotNull IgdceDto igdceDto) {
        igdceDto.getClass();
        Boolean enabled = igdceDto.getEnabled();
        return new Igdce(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Igfpid toDomain(@NotNull IgfpidDto igfpidDto) {
        igfpidDto.getClass();
        Boolean enabled = igfpidDto.getEnabled();
        return new Igfpid(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Imldth toDomain(@NotNull ImldthDto imldthDto) {
        imldthDto.getClass();
        Boolean enabled = imldthDto.getEnabled();
        return new Imldth(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final ItsH toDomain(@NotNull ItsHDto itsHDto) {
        itsHDto.getClass();
        Boolean enabled = itsHDto.getEnabled();
        return new ItsH(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Ixbp toDomain(@NotNull IxbpDto ixbpDto) {
        ixbpDto.getClass();
        Boolean enabled = ixbpDto.getEnabled();
        return new Ixbp(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Msp toDomain(@NotNull MspDto mspDto) {
        mspDto.getClass();
        Boolean enabled = mspDto.getEnabled();
        return new Msp(enabled != null ? enabled.booleanValue() : true);
    }

    @NotNull
    public static final Ntz toDomain(@NotNull NtzDto ntzDto) {
        ntzDto.getClass();
        Boolean enabled = ntzDto.getEnabled();
        return new Ntz(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Sc toDomain(@NotNull ScDto scDto) {
        scDto.getClass();
        Boolean enabled = scDto.getEnabled();
        return new Sc(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Skist toDomain(@NotNull SkistDto skistDto) {
        skistDto.getClass();
        Boolean enabled = skistDto.getEnabled();
        return new Skist(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final Sks toDomain(@NotNull SksDto sksDto) {
        sksDto.getClass();
        Boolean enabled = sksDto.getEnabled();
        return new Sks(enabled != null ? enabled.booleanValue() : false);
    }

    @NotNull
    public static final BackendConfig toDomain(@NotNull BackendConfigDto backendConfigDto, @NotNull String str, long j2) {
        FeatureFlags domain;
        backendConfigDto.getClass();
        str.getClass();
        Integer configExpirySeconds = backendConfigDto.getConfigExpirySeconds();
        int iIntValue = configExpirySeconds != null ? configExpirySeconds.intValue() : 0;
        FeatureFlagsDto featureFlags = backendConfigDto.getFeatureFlags();
        if (featureFlags == null || (domain = toDomain(featureFlags)) == null) {
            domain = defaultFeatureFlags;
        }
        FeatureFlags featureFlags2 = domain;
        Integer eventSampleRate = backendConfigDto.getEventSampleRate();
        return new BackendConfig(j2, str, iIntValue, featureFlags2, eventSampleRate != null ? eventSampleRate.intValue() : 30);
    }

    @NotNull
    public static final M toDomain(@NotNull MDto mDto) {
        mDto.getClass();
        List<String> c2 = mDto.getC();
        return new M(c2 != null ? CollectionsKt.S(c2) : EmptyList.f87280a);
    }

    @NotNull
    public static final Sa toDomain(@NotNull SaDto saDto) {
        M m2;
        saDto.getClass();
        Boolean enabled = saDto.getEnabled();
        boolean zBooleanValue = enabled != null ? enabled.booleanValue() : false;
        MDto _mVar = saDto.get_m();
        if (_mVar == null || (m2 = toDomain(_mVar)) == null) {
            m2 = new M(EmptyList.f87280a);
        }
        return new Sa(zBooleanValue, m2);
    }

    @NotNull
    public static final Spr toDomain(@NotNull SprDto sprDto) {
        M m2;
        sprDto.getClass();
        MDto _mVar = sprDto.get_m();
        if (_mVar == null || (m2 = toDomain(_mVar)) == null) {
            m2 = new M(EmptyList.f87280a);
        }
        Boolean enabled = sprDto.getEnabled();
        return new Spr(m2, enabled != null ? enabled.booleanValue() : false);
    }
}
