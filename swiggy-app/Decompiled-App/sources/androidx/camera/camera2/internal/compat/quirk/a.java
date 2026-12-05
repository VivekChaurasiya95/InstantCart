package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.impl.d1;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements androidx.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1027a;

    public /* synthetic */ a(int i2) {
        this.f1027a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:184:0x0367  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:244:0x0492  */
    /* JADX WARN: Code duplicated, block: B:248:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:250:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:253:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:255:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:257:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:258:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:261:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:263:0x04db  */
    /* JADX WARN: Code duplicated, block: B:265:0x04df  */
    /* JADX WARN: Code duplicated, block: B:266:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:270:0x04e7  */
    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zContains;
        boolean z5;
        boolean z6;
        d1 d1Var = (d1) obj;
        switch (this.f1027a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                List list = ImageCapturePixelHDRPlusQuirk.f1014a;
                String str2 = Build.MODEL;
                if (d1Var.a(ImageCapturePixelHDRPlusQuirk.class, list.contains(str2) && "Google".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT >= 26)) {
                    arrayList.add(new ImageCapturePixelHDRPlusQuirk());
                }
                if (d1Var.a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.c())) {
                    arrayList.add(new ExtraCroppingQuirk());
                }
                List list2 = Nexus4AndroidLTargetAspectRatioQuirk.f1021a;
                String str3 = Build.BRAND;
                "GOOGLE".equalsIgnoreCase(str3);
                if (d1Var.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                if (d1Var.a(ExcludedSupportedSizesQuirk.class, ("OnePlus".equalsIgnoreCase(str3) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) || ("OnePlus".equalsIgnoreCase(str3) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) || (("HUAWEI".equalsIgnoreCase(str3) && "HWANE".equalsIgnoreCase(Build.DEVICE)) || ExcludedSupportedSizesQuirk.c() || ExcludedSupportedSizesQuirk.b() || ("REDMI".equalsIgnoreCase(str3) && "joyeuse".equalsIgnoreCase(Build.DEVICE))))) {
                    arrayList.add(new ExcludedSupportedSizesQuirk());
                }
                List list3 = CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.f1004a;
                Locale locale = Locale.US;
                if (d1Var.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, list3.contains(str2.toUpperCase(locale)))) {
                    arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
                }
                List list4 = PreviewPixelHDRnetQuirk.f1022a;
                String str4 = Build.MANUFACTURER;
                if (d1Var.a(PreviewPixelHDRnetQuirk.class, "Google".equals(str4) && PreviewPixelHDRnetQuirk.f1022a.contains(Build.DEVICE.toLowerCase(Locale.getDefault())))) {
                    arrayList.add(new PreviewPixelHDRnetQuirk());
                }
                if (d1Var.a(StillCaptureFlashStopRepeatingQuirk.class, "SAMSUNG".equals(str4.toUpperCase(locale)) && str2.toUpperCase(locale).startsWith("SM-A716"))) {
                    arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                r1 r1Var = ExtraSupportedSurfaceCombinationsQuirk.f1006a;
                String str5 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str5) || "heroqltetmo".equalsIgnoreCase(str5)) {
                    z = true;
                } else {
                    if ("google".equalsIgnoreCase(str3)) {
                        zContains = ExtraSupportedSurfaceCombinationsQuirk.f1007c.contains(str2.toUpperCase(locale));
                    } else {
                        zContains = false;
                    }
                    if (zContains || ExtraSupportedSurfaceCombinationsQuirk.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (d1Var.a(ExtraSupportedSurfaceCombinationsQuirk.class, z)) {
                    arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                if (d1Var.a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.f1009a.contains(new Pair(str4.toLowerCase(locale), str2.toLowerCase(locale))))) {
                    arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
                }
                if (d1Var.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, "Huawei".equalsIgnoreCase(str3) && "mha-l29".equalsIgnoreCase(str2))) {
                    arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                if (d1Var.a(TextureViewIsClosedQuirk.class, false)) {
                    arrayList.add(new TextureViewIsClosedQuirk());
                }
                if (d1Var.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                if (d1Var.a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.f1025a.contains(str2.toLowerCase(locale)))) {
                    arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                List list5 = ZslDisablerQuirk.f1026a;
                if (d1Var.a(ZslDisablerQuirk.class, ("samsung".equalsIgnoreCase(str3) && ZslDisablerQuirk.b(ZslDisablerQuirk.f1026a)) || ("xiaomi".equalsIgnoreCase(str3) && ZslDisablerQuirk.b(ZslDisablerQuirk.b)))) {
                    arrayList.add(new ZslDisablerQuirk());
                }
                if (d1Var.a(ExtraSupportedOutputSizeQuirk.class, "motorola".equalsIgnoreCase(str3) && "moto e5 play".equalsIgnoreCase(str2))) {
                    arrayList.add(new ExtraSupportedOutputSizeQuirk());
                }
                List list6 = InvalidVideoProfilesQuirk.f1017a;
                if ("samsung".equalsIgnoreCase(str3) && Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a")) {
                    z2 = true;
                } else {
                    List list7 = InvalidVideoProfilesQuirk.f1017a;
                    Locale locale2 = Locale.ROOT;
                    if (list7.contains(str2.toLowerCase(locale2))) {
                        String str6 = Build.ID;
                        if (str6.toLowerCase(locale2).startsWith("tp1a") || str6.toLowerCase(locale2).startsWith("td1a")) {
                            z2 = true;
                        } else if (!"redmi".equalsIgnoreCase(str3) || "xiaomi".equalsIgnoreCase(str3)) {
                            str = Build.ID;
                            if (!str.toLowerCase(locale2).startsWith("tkq1") || str.toLowerCase(locale2).startsWith("tp1a")) {
                                z2 = true;
                            } else if (InvalidVideoProfilesQuirk.b.contains(str2.toLowerCase(locale2))) {
                                if (Build.VERSION.SDK_INT == 33) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z2 = true;
                                } else {
                                    if (InvalidVideoProfilesQuirk.f1018c.contains(str2.toLowerCase(locale2))) {
                                        if (Build.VERSION.SDK_INT == 33) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            z2 = true;
                                        }
                                    }
                                    z2 = false;
                                }
                            } else {
                                if (InvalidVideoProfilesQuirk.f1018c.contains(str2.toLowerCase(locale2))) {
                                    if (Build.VERSION.SDK_INT == 33) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        z2 = true;
                                    }
                                }
                                z2 = false;
                            }
                        } else if (InvalidVideoProfilesQuirk.b.contains(str2.toLowerCase(locale2))) {
                            if (InvalidVideoProfilesQuirk.f1018c.contains(str2.toLowerCase(locale2))) {
                                if (Build.VERSION.SDK_INT == 33) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        } else {
                            if (Build.VERSION.SDK_INT == 33) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z2 = true;
                            } else {
                                if (InvalidVideoProfilesQuirk.f1018c.contains(str2.toLowerCase(locale2))) {
                                    if (Build.VERSION.SDK_INT == 33) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        z2 = true;
                                    }
                                }
                                z2 = false;
                            }
                        }
                    } else {
                        if ("redmi".equalsIgnoreCase(str3)) {
                            str = Build.ID;
                            if (str.toLowerCase(locale2).startsWith("tkq1")) {
                            }
                        } else {
                            str = Build.ID;
                            if (str.toLowerCase(locale2).startsWith("tkq1")) {
                            }
                        }
                        z2 = true;
                    }
                }
                if (d1Var.a(InvalidVideoProfilesQuirk.class, z2)) {
                    arrayList.add(new InvalidVideoProfilesQuirk());
                }
                if (d1Var.a(Preview3AThreadCrashQuirk.class, "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE))) {
                    arrayList.add(new Preview3AThreadCrashQuirk());
                }
                if (d1Var.a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.f1023a.containsKey(str2.toUpperCase(locale)))) {
                    arrayList.add(new SmallDisplaySizeQuirk());
                }
                if (d1Var.a(CaptureSessionShouldUseMrirQuirk.class, "google".equalsIgnoreCase(str3) && Build.VERSION.SDK_INT >= 35)) {
                    arrayList.add(new CaptureSessionShouldUseMrirQuirk());
                }
                b.f1028a = new f1(arrayList);
                in.swiggy.android.instamart_widgets.di.b.s("DeviceQuirks", "camera2 DeviceQuirks = ".concat(f1.c(b.f1028a)));
                break;
            case 1:
                ArrayList arrayList2 = new ArrayList();
                String str7 = Build.BRAND;
                if (("HUAWEI".equalsIgnoreCase(str7) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(str7) && "STK-LX1".equalsIgnoreCase(Build.MODEL))) {
                    z5 = true;
                } else {
                    String str8 = Build.FINGERPRINT;
                    if (!str8.startsWith("generic") && !str8.startsWith("unknown")) {
                        String str9 = Build.MODEL;
                        if (!str9.contains("google_sdk") && !str9.contains("Emulator") && !str9.contains("Cuttlefish") && !str9.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && ((!str7.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !Build.PRODUCT.equals("google_sdk"))) {
                            Build.HARDWARE.contains("ranchu");
                        }
                    }
                    z5 = false;
                }
                if (d1Var.a(ImageCaptureRotationOptionQuirk.class, z5)) {
                    arrayList2.add(new ImageCaptureRotationOptionQuirk());
                }
                if (d1Var.a(SurfaceOrderQuirk.class, true)) {
                    arrayList2.add(new SurfaceOrderQuirk());
                }
                HashSet hashSet = CaptureFailedRetryQuirk.f1652a;
                Locale locale3 = Locale.US;
                String upperCase = str7.toUpperCase(locale3);
                String str10 = Build.MODEL;
                if (d1Var.a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.f1652a.contains(Pair.create(upperCase, str10.toUpperCase(locale3))))) {
                    arrayList2.add(new CaptureFailedRetryQuirk());
                }
                if (d1Var.a(LowMemoryQuirk.class, LowMemoryQuirk.f1655a.contains(str10.toUpperCase(locale3)))) {
                    arrayList2.add(new LowMemoryQuirk());
                }
                HashSet hashSet2 = LargeJpegImageQuirk.f1654a;
                if (d1Var.a(LargeJpegImageQuirk.class, "Samsung".equalsIgnoreCase(str7) || LargeJpegImageQuirk.b())) {
                    arrayList2.add(new LargeJpegImageQuirk());
                }
                HashSet hashSet3 = IncorrectJpegMetadataQuirk.f1653a;
                if (d1Var.a(IncorrectJpegMetadataQuirk.class, "Samsung".equalsIgnoreCase(str7) && IncorrectJpegMetadataQuirk.f1653a.contains(Build.DEVICE.toUpperCase(locale3)))) {
                    arrayList2.add(new IncorrectJpegMetadataQuirk());
                }
                androidx.camera.core.internal.compat.quirk.a.f1656a = new f1(arrayList2);
                in.swiggy.android.instamart_widgets.di.b.s("DeviceQuirks", "core DeviceQuirks = ".concat(f1.c(androidx.camera.core.internal.compat.quirk.a.f1656a)));
                break;
            default:
                ArrayList arrayList3 = new ArrayList();
                if (Build.VERSION.SDK_INT < 33) {
                    String str11 = Build.MANUFACTURER;
                    if ("SAMSUNG".equalsIgnoreCase(str11)) {
                        String str12 = Build.DEVICE;
                        if (!"F2Q".equalsIgnoreCase(str12) && !"Q2Q".equalsIgnoreCase(str12)) {
                            if (("OPPO".equalsIgnoreCase(str11) || !"OP4E75L1".equalsIgnoreCase(Build.DEVICE)) && (!"LENOVO".equalsIgnoreCase(str11) || !"Q706F".equalsIgnoreCase(Build.DEVICE))) {
                                z6 = false;
                            }
                        }
                        z6 = true;
                    } else if ("OPPO".equalsIgnoreCase(str11)) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                if (d1Var.a(SurfaceViewStretchedQuirk.class, z6)) {
                    arrayList3.add(new SurfaceViewStretchedQuirk());
                }
                if (d1Var.a(SurfaceViewNotCroppedByParentQuirk.class, "XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) && "M2101K7AG".equalsIgnoreCase(Build.MODEL))) {
                    arrayList3.add(new SurfaceViewNotCroppedByParentQuirk());
                }
                androidx.camera.view.internal.compat.quirk.a.f2008a = new f1(arrayList3);
                in.swiggy.android.instamart_widgets.di.b.s("DeviceQuirks", "view DeviceQuirks = ".concat(f1.c(androidx.camera.view.internal.compat.quirk.a.f2008a)));
                break;
        }
    }
}
