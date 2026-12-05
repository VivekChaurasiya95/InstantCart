package com.fingerprintjs.android.fingerprint.fingerprinting_signals;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.info_providers.g;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoV2Signal;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal;", "Lcom/fingerprintjs/android/fingerprint/info_providers/g;", "value", "<init>", "(Lcom/fingerprintjs/android/fingerprint/info_providers/g;)V", "", "getHashableString", "()Ljava/lang/String;", "Lcom/fingerprintjs/android/fingerprint/info_providers/g;", "getValue", "()Lcom/fingerprintjs/android/fingerprint/info_providers/g;", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "getInfo", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "info", "Companion", "fingerprint_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProcCpuInfoV2Signal extends FingerprintingSignal<g> {

    @NotNull
    private final g value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final FingerprintingSignal.Info info = new FingerprintingSignal.Info(Fingerprinter$Version.V_4, null, StabilityLevel.STABLE);

    @NotNull
    private static final Set<String> CPUINFO_IGNORED_COMMON_PROPS = x0.b("processor");

    @NotNull
    private static final Set<String> CPUINFO_IGNORED_PER_PROC_PROPS = x.U(new String[]{"bogomips", "cpu mhz"});

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/ProcCpuInfoV2Signal$Companion;", "", "()V", "CPUINFO_IGNORED_COMMON_PROPS", "", "", "CPUINFO_IGNORED_PER_PROC_PROPS", "info", "Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "getInfo", "()Lcom/fingerprintjs/android/fingerprint/fingerprinting_signals/FingerprintingSignal$Info;", "fingerprint_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FingerprintingSignal.Info getInfo() {
            return ProcCpuInfoV2Signal.info;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcCpuInfoV2Signal(@NotNull g gVar) {
        super(null);
        gVar.getClass();
        List list = gVar.f16446a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Set<String> set = CPUINFO_IGNORED_COMMON_PROPS;
            String lowerCase = ((String) ((Pair) obj).f87263a).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!set.contains(lowerCase)) {
                arrayList.add(obj);
            }
        }
        List<List> list2 = gVar.b;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        for (List list3 : list2) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list3) {
                Set<String> set2 = CPUINFO_IGNORED_PER_PROC_PROPS;
                String lowerCase2 = ((String) ((Pair) obj2).f87263a).toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if (!set2.contains(lowerCase2)) {
                    arrayList3.add(obj2);
                }
            }
            arrayList2.add(arrayList3);
        }
        this.value = new g(arrayList, arrayList2);
    }

    @Override // com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal
    @NotNull
    public String getHashableString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getValue().f16446a);
        sb.append(getValue().b);
        return sb.toString();
    }

    @Override // com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal
    @NotNull
    public FingerprintingSignal.Info getInfo() {
        return info;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal
    @NotNull
    public g getValue() {
        return this.value;
    }
}
