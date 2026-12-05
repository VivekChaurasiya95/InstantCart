package com.swiggy.app.core.deviceid.lib.infoproviders;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AbiTypeSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AccessibilityEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AdbEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AlarmAlertPathSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AndroidVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ApplicationsDetailedListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ApplicationsListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AvailableLocalesSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.BatteryFullCapacitySignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.BatteryHealthSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CameraListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CodecListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.CoresCountSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DataRoamingEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DateFormatSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DefaultInputMethodSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DefaultLanguageSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.DevelopmentSettingsEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.EncryptionStatusSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.EndButtonBehaviourSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintSensorStatusSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FontScaleSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FreeExternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FreeInternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.GlesVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.HttpProxySignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.InputDevicesSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.InputDevicesV2Signal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.IsPinSecurityEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.KernelVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ManufacturerNameSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ModelNameSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ProcCpuInfoSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ProcCpuInfoV2Signal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.RegionCountrySignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.RingtoneSourceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.RttCallingModeSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.ScreenOffTimeoutSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SdkVersionSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SecurityProvidersSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SensorsSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.SystemApplicationsListSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TextAutoPunctuateSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TextAutoReplaceEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.Time12Or24Signal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TimezoneSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalExternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalInternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalRamSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TouchExplorationEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TransitionAnimationScaleSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.WindowAnimationScaleSignal;
import com.fingerprintjs.android.fingerprint.info_providers.t;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.swiggy.android.dw.schema.properties.g1;
import com.swiggy.app.core.deviceid.lib.info.u0;
import com.swiggy.app.core.deviceid.lib.info.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.app.core.deviceid.lib.infoproviders.FjsSignalsProvider$getInfo$2", f = "FjsSignalsProvider.android.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcom/swiggy/app/core/deviceid/lib/info/v0;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcom/swiggy/app/core/deviceid/lib/info/v0;"}, k = 3, mv = {2, 0, 0})
final class FjsSignalsProvider$getInfo$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super v0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f26520a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FjsSignalsProvider$getInfo$2(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f26520a = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FjsSignalsProvider$getInfo$2(this.f26520a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FjsSignalsProvider$getInfo$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:220:0x045b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        char c2;
        String strK;
        String str;
        String strJ;
        String string;
        Fingerprinter$Version removedInVersion;
        String strName;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        FingerprintingSignalsProvider fingerprintingSignalsProviderA = this.f26520a.f26535a.a();
        List<FingerprintingSignal<?>> signalsMatching = fingerprintingSignalsProviderA != null ? fingerprintingSignalsProviderA.getSignalsMatching(Fingerprinter$Version.V_5, StabilityLevel.OPTIMAL) : null;
        if (signalsMatching == null) {
            signalsMatching = EmptyList.f87280a;
        }
        signalsMatching.getClass();
        List<FingerprintingSignal<?>> list = signalsMatching;
        char c3 = '\n';
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        int i2 = 0;
        for (Object obj2 : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            FingerprintingSignal fingerprintingSignal = (FingerprintingSignal) obj2;
            fingerprintingSignal.getClass();
            String simpleName = fingerprintingSignal.getClass().getSimpleName();
            if ((fingerprintingSignal instanceof AbiTypeSignal) || (fingerprintingSignal instanceof AccessibilityEnabledSignal) || (fingerprintingSignal instanceof AdbEnabledSignal) || (fingerprintingSignal instanceof AlarmAlertPathSignal) || (fingerprintingSignal instanceof AndroidVersionSignal)) {
                string = in.swiggy.android.widget.rxcards.viewmodels.rig.h.L(fingerprintingSignal);
            } else if (fingerprintingSignal instanceof ApplicationsListSignal) {
                StringBuilder sb = new StringBuilder();
                for (t tVar : (Iterable) fingerprintingSignal.getValue()) {
                    tVar.getClass();
                    sb.append(tVar);
                    sb.append(c3);
                }
                string = sb.toString();
            } else if (fingerprintingSignal instanceof AvailableLocalesSignal) {
                StringBuilder sb2 = new StringBuilder();
                for (String str2 : (Iterable) fingerprintingSignal.getValue()) {
                    str2.getClass();
                    sb2.append(str2);
                    sb2.append(c3);
                }
                string = sb2.toString();
            } else if ((fingerprintingSignal instanceof BatteryFullCapacitySignal) || (fingerprintingSignal instanceof BatteryHealthSignal)) {
                string = in.swiggy.android.widget.rxcards.viewmodels.rig.h.L(fingerprintingSignal);
            } else if (fingerprintingSignal instanceof CameraListSignal) {
                string = in.swiggy.android.widget.rxcards.viewmodels.rig.h.J(fingerprintingSignal, new g1(16));
            } else if (fingerprintingSignal instanceof CodecListSignal) {
                string = in.swiggy.android.widget.rxcards.viewmodels.rig.h.J(fingerprintingSignal, new g1(17));
            } else if (fingerprintingSignal instanceof CoresCountSignal) {
                string = String.valueOf(((Number) fingerprintingSignal.getValue()).intValue());
            } else if ((fingerprintingSignal instanceof DataRoamingEnabledSignal) || (fingerprintingSignal instanceof DateFormatSignal) || (fingerprintingSignal instanceof DefaultInputMethodSignal) || (fingerprintingSignal instanceof DefaultLanguageSignal) || (fingerprintingSignal instanceof DevelopmentSettingsEnabledSignal) || (fingerprintingSignal instanceof EncryptionStatusSignal) || (fingerprintingSignal instanceof EndButtonBehaviourSignal) || (fingerprintingSignal instanceof FingerprintSensorStatusSignal) || (fingerprintingSignal instanceof FingerprintSignal) || (fingerprintingSignal instanceof FontScaleSignal) || (fingerprintingSignal instanceof GlesVersionSignal) || (fingerprintingSignal instanceof HttpProxySignal)) {
                string = in.swiggy.android.widget.rxcards.viewmodels.rig.h.L(fingerprintingSignal);
            } else if (fingerprintingSignal instanceof InputDevicesSignal) {
                string = in.swiggy.android.widget.rxcards.viewmodels.rig.h.J(fingerprintingSignal, new g1(18));
            } else if (fingerprintingSignal instanceof InputDevicesV2Signal) {
                string = in.swiggy.android.widget.rxcards.viewmodels.rig.h.J(fingerprintingSignal, new g1(19));
            } else if (fingerprintingSignal instanceof IsPinSecurityEnabledSignal) {
                string = String.valueOf(((Boolean) fingerprintingSignal.getValue()).booleanValue());
            } else if ((fingerprintingSignal instanceof KernelVersionSignal) || (fingerprintingSignal instanceof ManufacturerNameSignal) || (fingerprintingSignal instanceof ModelNameSignal)) {
                string = in.swiggy.android.widget.rxcards.viewmodels.rig.h.L(fingerprintingSignal);
            } else {
                if (fingerprintingSignal instanceof ProcCpuInfoSignal) {
                    StringBuilder sb3 = new StringBuilder();
                    Iterator<T> it = ((ProcCpuInfoSignal) fingerprintingSignal).getValue().entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        sb3.append(in.swiggy.android.widget.rxcards.viewmodels.rig.h.H(new Pair(entry.getKey(), entry.getValue())));
                        sb3.append(c3);
                    }
                    string = sb3.toString();
                } else {
                    if (fingerprintingSignal instanceof ProcCpuInfoV2Signal) {
                        StringBuilder sb4 = new StringBuilder();
                        ProcCpuInfoV2Signal procCpuInfoV2Signal = (ProcCpuInfoV2Signal) fingerprintingSignal;
                        for (Pair pair : procCpuInfoV2Signal.getValue().f16446a) {
                            sb4.append(pair.f87263a + " : " + pair.b);
                            sb4.append(c3);
                        }
                        sb4.append(c3);
                        int i4 = 0;
                        for (Object obj3 : procCpuInfoV2Signal.getValue().b) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                a0.p();
                                throw null;
                            }
                            sb4.append("Processor : " + i4);
                            sb4.append(c3);
                            for (Pair pair2 : (List) obj3) {
                                sb4.append(pair2.f87263a + " : " + pair2.b);
                                c3 = '\n';
                                sb4.append('\n');
                            }
                            if (i4 != a0.i(procCpuInfoV2Signal.getValue().b)) {
                                sb4.append(c3);
                            }
                            i4 = i5;
                            c3 = '\n';
                        }
                        strJ = sb4.toString();
                    } else if ((fingerprintingSignal instanceof RegionCountrySignal) || (fingerprintingSignal instanceof RingtoneSourceSignal) || (fingerprintingSignal instanceof RttCallingModeSignal) || (fingerprintingSignal instanceof ScreenOffTimeoutSignal) || (fingerprintingSignal instanceof SdkVersionSignal)) {
                        strJ = in.swiggy.android.widget.rxcards.viewmodels.rig.h.L(fingerprintingSignal);
                    } else if (fingerprintingSignal instanceof SecurityProvidersSignal) {
                        StringBuilder sb5 = new StringBuilder();
                        for (Pair pair3 : (Iterable) fingerprintingSignal.getValue()) {
                            pair3.getClass();
                            sb5.append(in.swiggy.android.widget.rxcards.viewmodels.rig.h.H(pair3));
                            sb5.append('\n');
                        }
                        strJ = sb5.toString();
                    } else if (fingerprintingSignal instanceof SensorsSignal) {
                        strJ = in.swiggy.android.widget.rxcards.viewmodels.rig.h.J(fingerprintingSignal, new g1(20));
                    } else {
                        if (fingerprintingSignal instanceof SystemApplicationsListSignal) {
                            StringBuilder sb6 = new StringBuilder();
                            for (t tVar2 : (Iterable) fingerprintingSignal.getValue()) {
                                tVar2.getClass();
                                sb6.append(tVar2.f16452a);
                                sb6.append('\n');
                            }
                            c2 = '\n';
                            strK = sb6.toString();
                        } else {
                            c2 = '\n';
                            if ((fingerprintingSignal instanceof TextAutoPunctuateSignal) || (fingerprintingSignal instanceof TextAutoReplaceEnabledSignal) || (fingerprintingSignal instanceof Time12Or24Signal) || (fingerprintingSignal instanceof TimezoneSignal)) {
                                strK = in.swiggy.android.widget.rxcards.viewmodels.rig.h.L(fingerprintingSignal);
                            } else if ((fingerprintingSignal instanceof TotalInternalStorageSpaceSignal) || (fingerprintingSignal instanceof TotalRamSignal)) {
                                strK = in.swiggy.android.widget.rxcards.viewmodels.rig.h.K(fingerprintingSignal);
                            } else if ((fingerprintingSignal instanceof TouchExplorationEnabledSignal) || (fingerprintingSignal instanceof TransitionAnimationScaleSignal) || (fingerprintingSignal instanceof WindowAnimationScaleSignal)) {
                                strK = in.swiggy.android.widget.rxcards.viewmodels.rig.h.L(fingerprintingSignal);
                            } else if (fingerprintingSignal instanceof ApplicationsDetailedListSignal) {
                                strK = in.swiggy.android.widget.rxcards.viewmodels.rig.h.J(fingerprintingSignal, new g1(21));
                            } else {
                                if (!(fingerprintingSignal instanceof FreeExternalStorageSpaceSignal) && !(fingerprintingSignal instanceof FreeInternalStorageSpaceSignal) && !(fingerprintingSignal instanceof TotalExternalStorageSpaceSignal)) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                strK = in.swiggy.android.widget.rxcards.viewmodels.rig.h.K(fingerprintingSignal);
                            }
                        }
                        str = strK;
                    }
                    str = strJ;
                    c2 = '\n';
                }
                String strName2 = fingerprintingSignal.getInfo().getStabilityLevel().name();
                String strName3 = fingerprintingSignal.getInfo().getAddedInVersion().name();
                removedInVersion = fingerprintingSignal.getInfo().getRemovedInVersion();
                if (removedInVersion != null || (strName = removedInVersion.name()) == null) {
                    Fingerprinter$Version.Companion.getClass();
                    strName = ((Fingerprinter$Version) x.H(Fingerprinter$Version.values())).name();
                }
                arrayList.add(new u0(simpleName, str, strName2, strName3, strName));
                c3 = c2;
                i2 = i3;
            }
            c2 = c3;
            str = string;
            String strName4 = fingerprintingSignal.getInfo().getStabilityLevel().name();
            String strName5 = fingerprintingSignal.getInfo().getAddedInVersion().name();
            removedInVersion = fingerprintingSignal.getInfo().getRemovedInVersion();
            if (removedInVersion != null) {
                Fingerprinter$Version.Companion.getClass();
                strName = ((Fingerprinter$Version) x.H(Fingerprinter$Version.values())).name();
            } else {
                Fingerprinter$Version.Companion.getClass();
                strName = ((Fingerprinter$Version) x.H(Fingerprinter$Version.values())).name();
            }
            arrayList.add(new u0(simpleName, str, strName4, strName5, strName));
            c3 = c2;
            i2 = i3;
        }
        return new v0(arrayList);
    }
}
