package com.fingerprintjs.android.fingerprint.tools;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AbiTypeSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AccessibilityEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AdbEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AlarmAlertPathSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.AndroidVersionSignal;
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
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalInternalStorageSpaceSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TotalRamSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TouchExplorationEnabledSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.TransitionAnimationScaleSignal;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.WindowAnimationScaleSignal;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:23:0x0387  */
    public static ArrayList a(final FingerprintingSignalsProvider fingerprintingSignalsProvider, Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        FingerprintingSignal fingerprintingSignal;
        List<Pair> listJ;
        FingerprintingSignal fingerprintingSignal2;
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_5) >= 0) {
            com.google.gson.internal.c.t("Failed requirement.");
            return null;
        }
        int[] iArr = b.f16464a;
        StabilityLevel stabilityLevel2 = iArr[fingerprinter$Version.ordinal()] == 1 ? StabilityLevel.UNIQUE : stabilityLevel;
        if (iArr[fingerprinter$Version.ordinal()] == 1) {
            fingerprintingSignal = null;
            listJ = a0.j(new Pair(AdbEnabledSignal.INSTANCE.getInfo(), new Function0<AdbEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getAdbEnabledSignal();
                }
            }), new Pair(DevelopmentSettingsEnabledSignal.INSTANCE.getInfo(), new Function0<DevelopmentSettingsEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDevelopmentSettingsEnabledSignal();
                }
            }), new Pair(HttpProxySignal.INSTANCE.getInfo(), new Function0<HttpProxySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getHttpProxySignal();
                }
            }), new Pair(TransitionAnimationScaleSignal.INSTANCE.getInfo(), new Function0<TransitionAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTransitionAnimationScaleSignal();
                }
            }), new Pair(WindowAnimationScaleSignal.INSTANCE.getInfo(), new Function0<WindowAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getWindowAnimationScaleSignal();
                }
            }), new Pair(DataRoamingEnabledSignal.INSTANCE.getInfo(), new Function0<DataRoamingEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$6
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDataRoamingEnabledSignal();
                }
            }), new Pair(AccessibilityEnabledSignal.INSTANCE.getInfo(), new Function0<AccessibilityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$7
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getAccessibilityEnabledSignal();
                }
            }), new Pair(DefaultInputMethodSignal.INSTANCE.getInfo(), new Function0<DefaultInputMethodSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$8
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDefaultInputMethodSignal();
                }
            }), new Pair(RttCallingModeSignal.INSTANCE.getInfo(), new Function0<RttCallingModeSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$9
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getRttCallingModeSignal();
                }
            }), new Pair(TouchExplorationEnabledSignal.INSTANCE.getInfo(), new Function0<TouchExplorationEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$10
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTouchExplorationEnabledSignal();
                }
            }), new Pair(AlarmAlertPathSignal.INSTANCE.getInfo(), new Function0<AlarmAlertPathSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$11
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getAlarmAlertPathSignal();
                }
            }), new Pair(DateFormatSignal.INSTANCE.getInfo(), new Function0<DateFormatSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$12
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDateFormatSignal();
                }
            }), new Pair(EndButtonBehaviourSignal.INSTANCE.getInfo(), new Function0<EndButtonBehaviourSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$13
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getEndButtonBehaviourSignal();
                }
            }), new Pair(FontScaleSignal.INSTANCE.getInfo(), new Function0<FontScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$14
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getFontScaleSignal();
                }
            }), new Pair(ScreenOffTimeoutSignal.INSTANCE.getInfo(), new Function0<ScreenOffTimeoutSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$15
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getScreenOffTimeoutSignal();
                }
            }), new Pair(TextAutoReplaceEnabledSignal.INSTANCE.getInfo(), new Function0<TextAutoReplaceEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$16
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTextAutoReplaceEnabledSignal();
                }
            }), new Pair(TextAutoPunctuateSignal.INSTANCE.getInfo(), new Function0<TextAutoPunctuateSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$17
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTextAutoPunctuateSignal();
                }
            }), new Pair(Time12Or24Signal.INSTANCE.getInfo(), new Function0<Time12Or24Signal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$18
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTime12Or24Signal();
                }
            }), new Pair(IsPinSecurityEnabledSignal.INSTANCE.getInfo(), new Function0<IsPinSecurityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$19
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.isPinSecurityEnabledSignal();
                }
            }), new Pair(FingerprintSensorStatusSignal.INSTANCE.getInfo(), new Function0<FingerprintSensorStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$20
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getFingerprintSensorStatusSignal();
                }
            }), new Pair(RingtoneSourceSignal.INSTANCE.getInfo(), new Function0<RingtoneSourceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$21
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getRingtoneSourceSignal();
                }
            }), new Pair(AvailableLocalesSignal.INSTANCE.getInfo(), new Function0<AvailableLocalesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$22
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getAvailableLocalesSignal();
                }
            }));
        } else {
            fingerprintingSignal = null;
            listJ = a0.j(new Pair(AdbEnabledSignal.INSTANCE.getInfo(), new Function0<AdbEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$23
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getAdbEnabledSignal();
                }
            }), new Pair(DevelopmentSettingsEnabledSignal.INSTANCE.getInfo(), new Function0<DevelopmentSettingsEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$24
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDevelopmentSettingsEnabledSignal();
                }
            }), new Pair(HttpProxySignal.INSTANCE.getInfo(), new Function0<HttpProxySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$25
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getHttpProxySignal();
                }
            }), new Pair(TransitionAnimationScaleSignal.INSTANCE.getInfo(), new Function0<TransitionAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$26
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTransitionAnimationScaleSignal();
                }
            }), new Pair(WindowAnimationScaleSignal.INSTANCE.getInfo(), new Function0<WindowAnimationScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$27
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getWindowAnimationScaleSignal();
                }
            }), new Pair(DataRoamingEnabledSignal.INSTANCE.getInfo(), new Function0<DataRoamingEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$28
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDataRoamingEnabledSignal();
                }
            }), new Pair(AccessibilityEnabledSignal.INSTANCE.getInfo(), new Function0<AccessibilityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$29
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getAccessibilityEnabledSignal();
                }
            }), new Pair(DefaultInputMethodSignal.INSTANCE.getInfo(), new Function0<DefaultInputMethodSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$30
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDefaultInputMethodSignal();
                }
            }), new Pair(TouchExplorationEnabledSignal.INSTANCE.getInfo(), new Function0<TouchExplorationEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$31
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTouchExplorationEnabledSignal();
                }
            }), new Pair(AlarmAlertPathSignal.INSTANCE.getInfo(), new Function0<AlarmAlertPathSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$32
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getAlarmAlertPathSignal();
                }
            }), new Pair(DateFormatSignal.INSTANCE.getInfo(), new Function0<DateFormatSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$33
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDateFormatSignal();
                }
            }), new Pair(EndButtonBehaviourSignal.INSTANCE.getInfo(), new Function0<EndButtonBehaviourSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$34
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getEndButtonBehaviourSignal();
                }
            }), new Pair(FontScaleSignal.INSTANCE.getInfo(), new Function0<FontScaleSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$35
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getFontScaleSignal();
                }
            }), new Pair(ScreenOffTimeoutSignal.INSTANCE.getInfo(), new Function0<ScreenOffTimeoutSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$36
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getScreenOffTimeoutSignal();
                }
            }), new Pair(Time12Or24Signal.INSTANCE.getInfo(), new Function0<Time12Or24Signal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$37
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTime12Or24Signal();
                }
            }), new Pair(IsPinSecurityEnabledSignal.INSTANCE.getInfo(), new Function0<IsPinSecurityEnabledSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$38
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.isPinSecurityEnabledSignal();
                }
            }), new Pair(FingerprintSensorStatusSignal.INSTANCE.getInfo(), new Function0<FingerprintSensorStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$39
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getFingerprintSensorStatusSignal();
                }
            }), new Pair(RingtoneSourceSignal.INSTANCE.getInfo(), new Function0<RingtoneSourceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$40
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getRingtoneSourceSignal();
                }
            }), new Pair(AvailableLocalesSignal.INSTANCE.getInfo(), new Function0<AvailableLocalesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$41
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getAvailableLocalesSignal();
                }
            }), new Pair(RegionCountrySignal.INSTANCE.getInfo(), new Function0<RegionCountrySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$42
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getRegionCountrySignal();
                }
            }), new Pair(TimezoneSignal.INSTANCE.getInfo(), new Function0<TimezoneSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$43
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTimezoneSignal();
                }
            }), new Pair(DefaultLanguageSignal.INSTANCE.getInfo(), new Function0<DefaultLanguageSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getDeviceStateSignals$44
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getDefaultLanguageSignal();
                }
            }));
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listJ) {
            FingerprintingSignal.Info info = (FingerprintingSignal.Info) pair.f87263a;
            Function0 function0 = (Function0) pair.b;
            stabilityLevel2.getClass();
            info.getClass();
            function0.getClass();
            if (info.getStabilityLevel().atLeastAsStableAs$fingerprint_release(stabilityLevel2)) {
                Fingerprinter$Version addedInVersion = info.getAddedInVersion();
                Fingerprinter$Version removedInVersion = info.getRemovedInVersion();
                addedInVersion.getClass();
                if (fingerprinter$Version.getIntValue() < addedInVersion.getIntValue() || (removedInVersion != null && fingerprinter$Version.getIntValue() >= removedInVersion.getIntValue())) {
                    fingerprintingSignal2 = fingerprintingSignal;
                } else {
                    fingerprintingSignal2 = (FingerprintingSignal) function0.invoke();
                }
            } else {
                fingerprintingSignal2 = fingerprintingSignal;
            }
            if (fingerprintingSignal2 != null) {
                arrayList.add(fingerprintingSignal2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x02fc  */
    public static ArrayList b(final FingerprintingSignalsProvider fingerprintingSignalsProvider, Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        FingerprintingSignal fingerprintingSignal;
        List<Pair> listJ;
        FingerprintingSignal fingerprintingSignal2;
        stabilityLevel.getClass();
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_5) >= 0) {
            com.google.gson.internal.c.t("Failed requirement.");
            return null;
        }
        if (b.f16464a[fingerprinter$Version.ordinal()] == 1) {
            listJ = a0.j(new Pair(ManufacturerNameSignal.INSTANCE.getInfo(), new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getManufacturerNameSignal();
                }
            }), new Pair(ModelNameSignal.INSTANCE.getInfo(), new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getModelNameSignal();
                }
            }), new Pair(TotalRamSignal.INSTANCE.getInfo(), new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTotalRamSignal();
                }
            }), new Pair(TotalInternalStorageSpaceSignal.INSTANCE.getInfo(), new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getTotalInternalStorageSpaceSignal();
                }
            }), new Pair(ProcCpuInfoSignal.INSTANCE.getInfo(), new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getProcCpuInfoSignal();
                }
            }), new Pair(SensorsSignal.INSTANCE.getInfo(), new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$6
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getSensorsSignal();
                }
            }), new Pair(InputDevicesSignal.INSTANCE.getInfo(), new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$7
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return fingerprintingSignalsProvider.getInputDevicesSignal();
                }
            }));
            fingerprintingSignal = null;
        } else {
            Fingerprinter$Version fingerprinter$Version2 = Fingerprinter$Version.V_2;
            if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_3) > 0 || fingerprinter$Version.compareTo(fingerprinter$Version2) < 0) {
                fingerprintingSignal = null;
                listJ = a0.j(new Pair(ManufacturerNameSignal.INSTANCE.getInfo(), new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$21
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getManufacturerNameSignal();
                    }
                }), new Pair(ModelNameSignal.INSTANCE.getInfo(), new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$22
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getModelNameSignal();
                    }
                }), new Pair(TotalRamSignal.INSTANCE.getInfo(), new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$23
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getTotalRamSignal();
                    }
                }), new Pair(TotalInternalStorageSpaceSignal.INSTANCE.getInfo(), new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$24
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getTotalInternalStorageSpaceSignal();
                    }
                }), new Pair(ProcCpuInfoSignal.INSTANCE.getInfo(), new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$25
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getProcCpuInfoSignal();
                    }
                }), new Pair(ProcCpuInfoV2Signal.INSTANCE.getInfo(), new Function0<ProcCpuInfoV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$26
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getProcCpuInfoV2Signal();
                    }
                }), new Pair(SensorsSignal.INSTANCE.getInfo(), new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$27
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getSensorsSignal();
                    }
                }), new Pair(InputDevicesSignal.INSTANCE.getInfo(), new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$28
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getInputDevicesSignal();
                    }
                }), new Pair(InputDevicesV2Signal.INSTANCE.getInfo(), new Function0<InputDevicesV2Signal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$29
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getInputDevicesV2Signal();
                    }
                }), new Pair(BatteryHealthSignal.INSTANCE.getInfo(), new Function0<BatteryHealthSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$30
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getBatteryHealthSignal();
                    }
                }), new Pair(BatteryFullCapacitySignal.INSTANCE.getInfo(), new Function0<BatteryFullCapacitySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$31
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getBatteryFullCapacitySignal();
                    }
                }), new Pair(CameraListSignal.INSTANCE.getInfo(), new Function0<CameraListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$32
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getCameraListSignal();
                    }
                }), new Pair(GlesVersionSignal.INSTANCE.getInfo(), new Function0<GlesVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$33
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getGlesVersionSignal();
                    }
                }), new Pair(AbiTypeSignal.INSTANCE.getInfo(), new Function0<AbiTypeSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$34
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getAbiTypeSignal();
                    }
                }), new Pair(CoresCountSignal.INSTANCE.getInfo(), new Function0<CoresCountSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$35
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getCoresCountSignal();
                    }
                }));
            } else {
                fingerprintingSignal = null;
                listJ = a0.j(new Pair(ManufacturerNameSignal.INSTANCE.getInfo(), new Function0<ManufacturerNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$8
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getManufacturerNameSignal();
                    }
                }), new Pair(ModelNameSignal.INSTANCE.getInfo(), new Function0<ModelNameSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$9
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getModelNameSignal();
                    }
                }), new Pair(TotalRamSignal.INSTANCE.getInfo(), new Function0<TotalRamSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$10
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getTotalRamSignal();
                    }
                }), new Pair(TotalInternalStorageSpaceSignal.INSTANCE.getInfo(), new Function0<TotalInternalStorageSpaceSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$11
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getTotalInternalStorageSpaceSignal();
                    }
                }), new Pair(ProcCpuInfoSignal.INSTANCE.getInfo(), new Function0<ProcCpuInfoSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$12
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getProcCpuInfoSignal();
                    }
                }), new Pair(SensorsSignal.INSTANCE.getInfo(), new Function0<SensorsSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$13
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getSensorsSignal();
                    }
                }), new Pair(InputDevicesSignal.INSTANCE.getInfo(), new Function0<InputDevicesSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$14
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getInputDevicesSignal();
                    }
                }), new Pair(BatteryFullCapacitySignal.INSTANCE.getInfo(), new Function0<BatteryFullCapacitySignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$15
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getBatteryFullCapacitySignal();
                    }
                }), new Pair(BatteryHealthSignal.INSTANCE.getInfo(), new Function0<BatteryHealthSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$16
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getBatteryHealthSignal();
                    }
                }), new Pair(GlesVersionSignal.INSTANCE.getInfo(), new Function0<GlesVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$17
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getGlesVersionSignal();
                    }
                }), new Pair(AbiTypeSignal.INSTANCE.getInfo(), new Function0<AbiTypeSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$18
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getAbiTypeSignal();
                    }
                }), new Pair(CoresCountSignal.INSTANCE.getInfo(), new Function0<CoresCountSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$19
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getCoresCountSignal();
                    }
                }), new Pair(CameraListSignal.INSTANCE.getInfo(), new Function0<CameraListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getHardwareSignals$20
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fingerprintingSignalsProvider.getCameraListSignal();
                    }
                }));
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listJ) {
            FingerprintingSignal.Info info = (FingerprintingSignal.Info) pair.f87263a;
            Function0 function0 = (Function0) pair.b;
            info.getClass();
            function0.getClass();
            if (info.getStabilityLevel().atLeastAsStableAs$fingerprint_release(stabilityLevel)) {
                Fingerprinter$Version addedInVersion = info.getAddedInVersion();
                Fingerprinter$Version removedInVersion = info.getRemovedInVersion();
                addedInVersion.getClass();
                if (fingerprinter$Version.getIntValue() < addedInVersion.getIntValue() || (removedInVersion != null && fingerprinter$Version.getIntValue() >= removedInVersion.getIntValue())) {
                    fingerprintingSignal2 = fingerprintingSignal;
                } else {
                    fingerprintingSignal2 = (FingerprintingSignal) function0.invoke();
                }
            } else {
                fingerprintingSignal2 = fingerprintingSignal;
            }
            if (fingerprintingSignal2 != null) {
                arrayList.add(fingerprintingSignal2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ba  */
    public static ArrayList c(final FingerprintingSignalsProvider fingerprintingSignalsProvider, Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        FingerprintingSignal fingerprintingSignal;
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_5) >= 0) {
            com.google.gson.internal.c.t("Failed requirement.");
            return null;
        }
        int[] iArr = b.f16464a;
        if (iArr[fingerprinter$Version.ordinal()] == 1) {
            stabilityLevel = StabilityLevel.UNIQUE;
        }
        List<Pair> listC = iArr[fingerprinter$Version.ordinal()] == 1 ? z.c(new Pair(ApplicationsListSignal.INSTANCE.getInfo(), new Function0<ApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getApplicationsListSignal();
            }
        })) : a0.j(new Pair(ApplicationsListSignal.INSTANCE.getInfo(), new Function0<ApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getApplicationsListSignal();
            }
        }), new Pair(SystemApplicationsListSignal.INSTANCE.getInfo(), new Function0<SystemApplicationsListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getInstalledAppsSignals$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getSystemApplicationsListSignal();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listC) {
            FingerprintingSignal.Info info = (FingerprintingSignal.Info) pair.f87263a;
            Function0 function0 = (Function0) pair.b;
            stabilityLevel.getClass();
            info.getClass();
            function0.getClass();
            if (info.getStabilityLevel().atLeastAsStableAs$fingerprint_release(stabilityLevel)) {
                Fingerprinter$Version addedInVersion = info.getAddedInVersion();
                Fingerprinter$Version removedInVersion = info.getRemovedInVersion();
                addedInVersion.getClass();
                if (fingerprinter$Version.getIntValue() < addedInVersion.getIntValue() || (removedInVersion != null && fingerprinter$Version.getIntValue() >= removedInVersion.getIntValue())) {
                    fingerprintingSignal = null;
                } else {
                    fingerprintingSignal = (FingerprintingSignal) function0.invoke();
                }
            } else {
                fingerprintingSignal = null;
            }
            if (fingerprintingSignal != null) {
                arrayList.add(fingerprintingSignal);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00ed  */
    public static ArrayList d(final FingerprintingSignalsProvider fingerprintingSignalsProvider, Fingerprinter$Version fingerprinter$Version, StabilityLevel stabilityLevel) {
        FingerprintingSignal fingerprintingSignal;
        Fingerprinter$Version.Companion.getClass();
        if (fingerprinter$Version.compareTo(Fingerprinter$Version.V_5) >= 0) {
            com.google.gson.internal.c.t("Failed requirement.");
            return null;
        }
        List<Pair> listC = b.f16464a[fingerprinter$Version.ordinal()] == 1 ? z.c(new Pair(FingerprintSignal.INSTANCE.getInfo(), new Function0<FingerprintSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getFingerprintSignal();
            }
        })) : a0.j(new Pair(AndroidVersionSignal.INSTANCE.getInfo(), new Function0<AndroidVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getAndroidVersionSignal();
            }
        }), new Pair(SdkVersionSignal.INSTANCE.getInfo(), new Function0<SdkVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getSdkVersionSignal();
            }
        }), new Pair(KernelVersionSignal.INSTANCE.getInfo(), new Function0<KernelVersionSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getKernelVersionSignal();
            }
        }), new Pair(EncryptionStatusSignal.INSTANCE.getInfo(), new Function0<EncryptionStatusSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getEncryptionStatusSignal();
            }
        }), new Pair(SecurityProvidersSignal.INSTANCE.getInfo(), new Function0<SecurityProvidersSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getSecurityProvidersSignal();
            }
        }), new Pair(CodecListSignal.INSTANCE.getInfo(), new Function0<CodecListSignal>() { // from class: com.fingerprintjs.android.fingerprint.tools.FingerprintingLegacySchemeSupportExtensions$getOsBuildSignals$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return fingerprintingSignalsProvider.getCodecListSignal();
            }
        }));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listC) {
            FingerprintingSignal.Info info = (FingerprintingSignal.Info) pair.f87263a;
            Function0 function0 = (Function0) pair.b;
            info.getClass();
            function0.getClass();
            if (info.getStabilityLevel().atLeastAsStableAs$fingerprint_release(stabilityLevel)) {
                Fingerprinter$Version addedInVersion = info.getAddedInVersion();
                Fingerprinter$Version removedInVersion = info.getRemovedInVersion();
                addedInVersion.getClass();
                if (fingerprinter$Version.getIntValue() < addedInVersion.getIntValue() || (removedInVersion != null && fingerprinter$Version.getIntValue() >= removedInVersion.getIntValue())) {
                    fingerprintingSignal = null;
                } else {
                    fingerprintingSignal = (FingerprintingSignal) function0.invoke();
                }
            } else {
                fingerprintingSignal = null;
            }
            if (fingerprintingSignal != null) {
                arrayList.add(fingerprintingSignal);
            }
        }
        return arrayList;
    }
}
