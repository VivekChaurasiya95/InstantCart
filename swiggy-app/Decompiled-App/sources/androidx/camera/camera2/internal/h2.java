package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.SurfaceConfig$ConfigSize;
import androidx.camera.core.impl.SurfaceConfig$ConfigType;
import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class h2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f1103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.l f1104k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i.c f1105l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1106m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public androidx.camera.core.impl.i s;
    public final s1 u;
    public final u1 x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1095a = new ArrayList();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1096c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1097d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f1098e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1099f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f1100g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f1101h = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final com.moengage.core.internal.utils.a v = new com.moengage.core.internal.utils.a(2);
    public final f.b w = new f.b(5);

    public h2(Context context, String str, androidx.camera.camera2.internal.compat.r rVar, d dVar) throws CameraUnavailableException {
        List listSingletonList;
        int[] outputFormats;
        int[] iArr;
        boolean z;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        str.getClass();
        this.f1102i = str;
        dVar.getClass();
        this.f1103j = dVar;
        this.f1105l = new i.c(5);
        this.u = s1.b(context);
        try {
            androidx.camera.camera2.internal.compat.l lVarB = rVar.b(str);
            this.f1104k = lVarB;
            Integer num = (Integer) lVarB.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f1106m = num != null ? num.intValue() : 2;
            int[] iArr2 = (int[]) lVarB.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr2 != null) {
                for (int i2 : iArr2) {
                    if (i2 == 3) {
                        this.n = true;
                    } else if (i2 == 6) {
                        this.o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i2 == 16) {
                        this.r = true;
                    }
                }
            }
            u1 u1Var = new u1(this.f1104k);
            this.x = u1Var;
            ArrayList arrayList = this.f1095a;
            int i3 = this.f1106m;
            boolean z2 = this.n;
            boolean z3 = this.o;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            androidx.camera.core.impl.r1 r1Var = new androidx.camera.core.impl.r1();
            SurfaceConfig$ConfigType surfaceConfig$ConfigType = SurfaceConfig$ConfigType.PRIV;
            SurfaceConfig$ConfigSize surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.MAXIMUM;
            r1Var.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType, surfaceConfig$ConfigSize));
            arrayList3.add(r1Var);
            androidx.camera.core.impl.r1 r1Var2 = new androidx.camera.core.impl.r1();
            SurfaceConfig$ConfigType surfaceConfig$ConfigType2 = SurfaceConfig$ConfigType.JPEG;
            r1Var2.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize));
            arrayList3.add(r1Var2);
            androidx.camera.core.impl.r1 r1Var3 = new androidx.camera.core.impl.r1();
            SurfaceConfig$ConfigType surfaceConfig$ConfigType3 = SurfaceConfig$ConfigType.YUV;
            r1Var3.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize));
            arrayList3.add(r1Var3);
            androidx.camera.core.impl.r1 r1Var4 = new androidx.camera.core.impl.r1();
            SurfaceConfig$ConfigSize surfaceConfig$ConfigSize2 = SurfaceConfig$ConfigSize.PREVIEW;
            r1Var4.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
            androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1Var4);
            androidx.camera.core.impl.r1 r1VarF = androidx.activity.a.f(arrayList3, r1Var4);
            r1VarF.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
            androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1VarF);
            androidx.camera.core.impl.r1 r1VarF2 = androidx.activity.a.f(arrayList3, r1VarF);
            r1VarF2.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
            androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L, r1VarF2);
            androidx.camera.core.impl.r1 r1VarF3 = androidx.activity.a.f(arrayList3, r1VarF2);
            r1VarF3.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
            androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L, r1VarF3);
            androidx.camera.core.impl.r1 r1VarF4 = androidx.activity.a.f(arrayList3, r1VarF3);
            r1VarF4.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
            r1VarF4.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
            androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1VarF4);
            arrayList3.add(r1VarF4);
            arrayList2.addAll(arrayList3);
            if (i3 == 0 || i3 == 1 || i3 == 3) {
                ArrayList arrayList4 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var5 = new androidx.camera.core.impl.r1();
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L, r1Var5);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize3 = SurfaceConfig$ConfigSize.RECORD;
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize3, 0L, r1Var5);
                androidx.camera.core.impl.r1 r1VarF5 = androidx.activity.a.f(arrayList4, r1Var5);
                r1VarF5.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize3, 0L, r1VarF5);
                androidx.camera.core.impl.r1 r1VarF6 = androidx.activity.a.f(arrayList4, r1VarF5);
                r1VarF6.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize3, 0L, r1VarF6);
                androidx.camera.core.impl.r1 r1VarF7 = androidx.activity.a.f(arrayList4, r1VarF6);
                r1VarF7.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1VarF7.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize3, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize3, 0L, r1VarF7);
                androidx.camera.core.impl.r1 r1VarF8 = androidx.activity.a.f(arrayList4, r1VarF7);
                r1VarF8.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1VarF8.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize3, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize3, 0L, r1VarF8);
                androidx.camera.core.impl.r1 r1VarF9 = androidx.activity.a.f(arrayList4, r1VarF8);
                r1VarF9.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                r1VarF9.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1VarF9);
                arrayList4.add(r1VarF9);
                arrayList2.addAll(arrayList4);
            }
            if (i3 == 1 || i3 == 3) {
                ArrayList arrayList5 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var6 = new androidx.camera.core.impl.r1();
                r1Var6.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize, 0L, r1Var6);
                androidx.camera.core.impl.r1 r1VarF10 = androidx.activity.a.f(arrayList5, r1Var6);
                r1VarF10.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF10);
                androidx.camera.core.impl.r1 r1VarF11 = androidx.activity.a.f(arrayList5, r1VarF10);
                r1VarF11.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF11);
                androidx.camera.core.impl.r1 r1VarF12 = androidx.activity.a.f(arrayList5, r1VarF11);
                r1VarF12.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1VarF12.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1VarF12);
                androidx.camera.core.impl.r1 r1VarF13 = androidx.activity.a.f(arrayList5, r1VarF12);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize4 = SurfaceConfig$ConfigSize.VGA;
                r1VarF13.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize4, 0L));
                r1VarF13.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF13);
                androidx.camera.core.impl.r1 r1VarF14 = androidx.activity.a.f(arrayList5, r1VarF13);
                r1VarF14.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize4, 0L));
                r1VarF14.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF14);
                arrayList5.add(r1VarF14);
                arrayList2.addAll(arrayList5);
            }
            if (z2) {
                ArrayList arrayList6 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var7 = new androidx.camera.core.impl.r1();
                SurfaceConfig$ConfigType surfaceConfig$ConfigType4 = SurfaceConfig$ConfigType.RAW;
                r1Var7.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType4, surfaceConfig$ConfigSize));
                arrayList6.add(r1Var7);
                androidx.camera.core.impl.r1 r1Var8 = new androidx.camera.core.impl.r1();
                r1Var8.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType4, surfaceConfig$ConfigSize, 0L, r1Var8);
                androidx.camera.core.impl.r1 r1VarF15 = androidx.activity.a.f(arrayList6, r1Var8);
                r1VarF15.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType4, surfaceConfig$ConfigSize, 0L, r1VarF15);
                androidx.camera.core.impl.r1 r1VarF16 = androidx.activity.a.f(arrayList6, r1VarF15);
                r1VarF16.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1VarF16.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType4, surfaceConfig$ConfigSize, 0L, r1VarF16);
                androidx.camera.core.impl.r1 r1VarF17 = androidx.activity.a.f(arrayList6, r1VarF16);
                r1VarF17.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1VarF17.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType4, surfaceConfig$ConfigSize, 0L, r1VarF17);
                androidx.camera.core.impl.r1 r1VarF18 = androidx.activity.a.f(arrayList6, r1VarF17);
                r1VarF18.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                r1VarF18.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType4, surfaceConfig$ConfigSize, 0L, r1VarF18);
                androidx.camera.core.impl.r1 r1VarF19 = androidx.activity.a.f(arrayList6, r1VarF18);
                r1VarF19.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1VarF19.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType4, surfaceConfig$ConfigSize, 0L, r1VarF19);
                androidx.camera.core.impl.r1 r1VarF20 = androidx.activity.a.f(arrayList6, r1VarF19);
                r1VarF20.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                r1VarF20.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType4, surfaceConfig$ConfigSize, 0L, r1VarF20);
                arrayList6.add(r1VarF20);
                arrayList2.addAll(arrayList6);
            }
            if (z3 && i3 == 0) {
                ArrayList arrayList7 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var9 = new androidx.camera.core.impl.r1();
                r1Var9.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize, 0L, r1Var9);
                androidx.camera.core.impl.r1 r1VarF21 = androidx.activity.a.f(arrayList7, r1Var9);
                r1VarF21.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF21);
                androidx.camera.core.impl.r1 r1VarF22 = androidx.activity.a.f(arrayList7, r1VarF21);
                r1VarF22.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF22);
                arrayList7.add(r1VarF22);
                arrayList2.addAll(arrayList7);
            }
            if (i3 == 3) {
                ArrayList arrayList8 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var10 = new androidx.camera.core.impl.r1();
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L, r1Var10);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize5 = SurfaceConfig$ConfigSize.VGA;
                r1Var10.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize5, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1Var10);
                SurfaceConfig$ConfigType surfaceConfig$ConfigType5 = SurfaceConfig$ConfigType.RAW;
                r1Var10.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType5, surfaceConfig$ConfigSize));
                arrayList8.add(r1Var10);
                androidx.camera.core.impl.r1 r1Var11 = new androidx.camera.core.impl.r1();
                r1Var11.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1Var11.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize5, 0L));
                r1Var11.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType5, surfaceConfig$ConfigSize, 0L, r1Var11);
                arrayList8.add(r1Var11);
                arrayList2.addAll(arrayList8);
            }
            arrayList.addAll(arrayList2);
            i.c cVar = this.f1105l;
            String str2 = this.f1102i;
            if (((ExtraSupportedSurfaceCombinationsQuirk) cVar.b) == null) {
                listSingletonList = new ArrayList();
            } else {
                androidx.camera.core.impl.r1 r1Var12 = ExtraSupportedSurfaceCombinationsQuirk.f1006a;
                String str3 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str3) || "heroqltetmo".equalsIgnoreCase(str3)) {
                    ArrayList arrayList9 = new ArrayList();
                    listSingletonList = arrayList9;
                    if (str2.equals("1")) {
                        arrayList9.add(ExtraSupportedSurfaceCombinationsQuirk.f1006a);
                        listSingletonList = arrayList9;
                    }
                } else {
                    listSingletonList = ((!"google".equalsIgnoreCase(Build.BRAND) ? false : ExtraSupportedSurfaceCombinationsQuirk.f1007c.contains(Build.MODEL.toUpperCase(Locale.US))) || ExtraSupportedSurfaceCombinationsQuirk.b()) ? Collections.singletonList(ExtraSupportedSurfaceCombinationsQuirk.b) : Collections.EMPTY_LIST;
                }
            }
            arrayList.addAll(listSingletonList);
            if (this.r) {
                ArrayList arrayList10 = this.b;
                ArrayList arrayList11 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var13 = new androidx.camera.core.impl.r1();
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize6 = SurfaceConfig$ConfigSize.ULTRA_MAXIMUM;
                r1Var13.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize6, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L, r1Var13);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize7 = SurfaceConfig$ConfigSize.RECORD;
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize7, 0L, r1Var13);
                androidx.camera.core.impl.r1 r1VarF23 = androidx.activity.a.f(arrayList11, r1Var13);
                r1VarF23.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize6, 0L));
                r1VarF23.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize7, 0L, r1VarF23);
                androidx.camera.core.impl.r1 r1VarF24 = androidx.activity.a.f(arrayList11, r1VarF23);
                SurfaceConfig$ConfigType surfaceConfig$ConfigType6 = SurfaceConfig$ConfigType.RAW;
                r1VarF24.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType6, surfaceConfig$ConfigSize6));
                r1VarF24.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize7, 0L, r1VarF24);
                androidx.camera.core.impl.r1 r1VarF25 = androidx.activity.a.f(arrayList11, r1VarF24);
                r1VarF25.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize6, 0L));
                r1VarF25.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1VarF25);
                androidx.camera.core.impl.r1 r1VarF26 = androidx.activity.a.f(arrayList11, r1VarF25);
                r1VarF26.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize6, 0L));
                r1VarF26.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1VarF26);
                androidx.camera.core.impl.r1 r1VarF27 = androidx.activity.a.f(arrayList11, r1VarF26);
                r1VarF27.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType6, surfaceConfig$ConfigSize6, 0L));
                r1VarF27.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1VarF27);
                androidx.camera.core.impl.r1 r1VarF28 = androidx.activity.a.f(arrayList11, r1VarF27);
                r1VarF28.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize6, 0L));
                r1VarF28.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF28);
                androidx.camera.core.impl.r1 r1VarF29 = androidx.activity.a.f(arrayList11, r1VarF28);
                r1VarF29.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize6, 0L));
                r1VarF29.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF29);
                androidx.camera.core.impl.r1 r1VarF30 = androidx.activity.a.f(arrayList11, r1VarF29);
                r1VarF30.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType6, surfaceConfig$ConfigSize6, 0L));
                r1VarF30.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF30);
                androidx.camera.core.impl.r1 r1VarF31 = androidx.activity.a.f(arrayList11, r1VarF30);
                r1VarF31.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize6, 0L));
                r1VarF31.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType6, surfaceConfig$ConfigSize, 0L, r1VarF31);
                androidx.camera.core.impl.r1 r1VarF32 = androidx.activity.a.f(arrayList11, r1VarF31);
                r1VarF32.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize6, 0L));
                r1VarF32.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType6, surfaceConfig$ConfigSize, 0L, r1VarF32);
                androidx.camera.core.impl.r1 r1VarF33 = androidx.activity.a.f(arrayList11, r1VarF32);
                r1VarF33.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType6, surfaceConfig$ConfigSize6, 0L));
                r1VarF33.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType6, surfaceConfig$ConfigSize, 0L, r1VarF33);
                arrayList11.add(r1VarF33);
                arrayList10.addAll(arrayList11);
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.p = zHasSystemFeature;
            if (zHasSystemFeature) {
                ArrayList arrayList12 = this.f1096c;
                ArrayList arrayList13 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var14 = new androidx.camera.core.impl.r1();
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize8 = SurfaceConfig$ConfigSize.s1440p;
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize8, 0L, r1Var14);
                androidx.camera.core.impl.r1 r1VarF34 = androidx.activity.a.f(arrayList13, r1Var14);
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize8, 0L, r1VarF34);
                androidx.camera.core.impl.r1 r1VarF35 = androidx.activity.a.f(arrayList13, r1VarF34);
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize8, 0L, r1VarF35);
                androidx.camera.core.impl.r1 r1VarF36 = androidx.activity.a.f(arrayList13, r1VarF35);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize9 = SurfaceConfig$ConfigSize.s720p;
                r1VarF36.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize9, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize8, 0L, r1VarF36);
                androidx.camera.core.impl.r1 r1VarF37 = androidx.activity.a.f(arrayList13, r1VarF36);
                r1VarF37.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize9, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize8, 0L, r1VarF37);
                androidx.camera.core.impl.r1 r1VarF38 = androidx.activity.a.f(arrayList13, r1VarF37);
                r1VarF38.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize9, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize8, 0L, r1VarF38);
                androidx.camera.core.impl.r1 r1VarF39 = androidx.activity.a.f(arrayList13, r1VarF38);
                r1VarF39.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize9, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize8, 0L, r1VarF39);
                androidx.camera.core.impl.r1 r1VarF40 = androidx.activity.a.f(arrayList13, r1VarF39);
                r1VarF40.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize9, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize8, 0L, r1VarF40);
                androidx.camera.core.impl.r1 r1VarF41 = androidx.activity.a.f(arrayList13, r1VarF40);
                r1VarF41.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize9, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize8, 0L, r1VarF41);
                arrayList13.add(r1VarF41);
                arrayList12.addAll(arrayList13);
            }
            if (u1Var.b) {
                ArrayList arrayList14 = this.f1099f;
                ArrayList arrayList15 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var15 = new androidx.camera.core.impl.r1();
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize, 0L, r1Var15);
                androidx.camera.core.impl.r1 r1VarF42 = androidx.activity.a.f(arrayList15, r1Var15);
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF42);
                androidx.camera.core.impl.r1 r1VarF43 = androidx.activity.a.f(arrayList15, r1VarF42);
                r1VarF43.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L, r1VarF43);
                androidx.camera.core.impl.r1 r1VarF44 = androidx.activity.a.f(arrayList15, r1VarF43);
                r1VarF44.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF44);
                androidx.camera.core.impl.r1 r1VarF45 = androidx.activity.a.f(arrayList15, r1VarF44);
                r1VarF45.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize2, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize, 0L, r1VarF45);
                androidx.camera.core.impl.r1 r1VarF46 = androidx.activity.a.f(arrayList15, r1VarF45);
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L, r1VarF46);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize10 = SurfaceConfig$ConfigSize.RECORD;
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize10, 0L, r1VarF46);
                androidx.camera.core.impl.r1 r1VarF47 = androidx.activity.a.f(arrayList15, r1VarF46);
                r1VarF47.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1VarF47.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize10, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType3, surfaceConfig$ConfigSize10, 0L, r1VarF47);
                androidx.camera.core.impl.r1 r1VarF48 = androidx.activity.a.f(arrayList15, r1VarF47);
                r1VarF48.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize2, 0L));
                r1VarF48.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize10, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize10, 0L, r1VarF48);
                arrayList15.add(r1VarF48);
                arrayList14.addAll(arrayList15);
            }
            in.swiggy.android.mvvm.home.e1 e1Var = (in.swiggy.android.mvvm.home.e1) this.f1104k.b().b;
            e1Var.getClass();
            try {
                outputFormats = ((StreamConfigurationMap) e1Var.f57568a).getOutputFormats();
            } catch (IllegalArgumentException | NullPointerException e2) {
                in.swiggy.android.instamart_widgets.di.b.i0("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e2);
                outputFormats = null;
            }
            int[] iArr3 = outputFormats != null ? (int[]) outputFormats.clone() : null;
            if (iArr3 != null) {
                for (int i4 : iArr3) {
                    if (i4 == 4101) {
                        ArrayList arrayList16 = this.f1100g;
                        ArrayList arrayList17 = new ArrayList();
                        androidx.camera.core.impl.r1 r1Var16 = new androidx.camera.core.impl.r1();
                        SurfaceConfig$ConfigType surfaceConfig$ConfigType7 = SurfaceConfig$ConfigType.JPEG_R;
                        SurfaceConfig$ConfigSize surfaceConfig$ConfigSize11 = SurfaceConfig$ConfigSize.MAXIMUM;
                        r1Var16.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType7, surfaceConfig$ConfigSize11));
                        arrayList17.add(r1Var16);
                        androidx.camera.core.impl.r1 r1Var17 = new androidx.camera.core.impl.r1();
                        r1Var17.a(androidx.camera.core.impl.h.a(SurfaceConfig$ConfigType.PRIV, SurfaceConfig$ConfigSize.PREVIEW));
                        androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType7, surfaceConfig$ConfigSize11, 0L, r1Var17);
                        arrayList17.add(r1Var17);
                        arrayList16.addAll(arrayList17);
                        break;
                    }
                }
            }
            boolean zD = g2.d(this.f1104k);
            this.q = zD;
            if (zD && Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList18 = this.f1101h;
                ArrayList arrayList19 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var18 = new androidx.camera.core.impl.r1();
                SurfaceConfig$ConfigType surfaceConfig$ConfigType8 = SurfaceConfig$ConfigType.PRIV;
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize12 = SurfaceConfig$ConfigSize.s1440p;
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize12, 4L, r1Var18);
                androidx.camera.core.impl.r1 r1VarF49 = androidx.activity.a.f(arrayList19, r1Var18);
                SurfaceConfig$ConfigType surfaceConfig$ConfigType9 = SurfaceConfig$ConfigType.YUV;
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType9, surfaceConfig$ConfigSize12, 4L, r1VarF49);
                androidx.camera.core.impl.r1 r1VarF50 = androidx.activity.a.f(arrayList19, r1VarF49);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize13 = SurfaceConfig$ConfigSize.RECORD;
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize13, 3L, r1VarF50);
                androidx.camera.core.impl.r1 r1VarF51 = androidx.activity.a.f(arrayList19, r1VarF50);
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType9, surfaceConfig$ConfigSize13, 3L, r1VarF51);
                androidx.camera.core.impl.r1 r1VarF52 = androidx.activity.a.f(arrayList19, r1VarF51);
                SurfaceConfig$ConfigType surfaceConfig$ConfigType10 = SurfaceConfig$ConfigType.JPEG;
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize14 = SurfaceConfig$ConfigSize.MAXIMUM;
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType10, surfaceConfig$ConfigSize14, 2L, r1VarF52);
                androidx.camera.core.impl.r1 r1VarF53 = androidx.activity.a.f(arrayList19, r1VarF52);
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType9, surfaceConfig$ConfigSize14, 2L, r1VarF53);
                androidx.camera.core.impl.r1 r1VarF54 = androidx.activity.a.f(arrayList19, r1VarF53);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize15 = SurfaceConfig$ConfigSize.PREVIEW;
                r1VarF54.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize15, 1L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType10, surfaceConfig$ConfigSize14, 2L, r1VarF54);
                androidx.camera.core.impl.r1 r1VarF55 = androidx.activity.a.f(arrayList19, r1VarF54);
                r1VarF55.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize15, 1L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType9, surfaceConfig$ConfigSize14, 2L, r1VarF55);
                androidx.camera.core.impl.r1 r1VarF56 = androidx.activity.a.f(arrayList19, r1VarF55);
                r1VarF56.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize15, 1L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize13, 3L, r1VarF56);
                androidx.camera.core.impl.r1 r1VarF57 = androidx.activity.a.f(arrayList19, r1VarF56);
                r1VarF57.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize15, 1L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType9, surfaceConfig$ConfigSize13, 3L, r1VarF57);
                androidx.camera.core.impl.r1 r1VarF58 = androidx.activity.a.f(arrayList19, r1VarF57);
                r1VarF58.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize15, 1L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType9, surfaceConfig$ConfigSize15, 1L, r1VarF58);
                androidx.camera.core.impl.r1 r1VarF59 = androidx.activity.a.f(arrayList19, r1VarF58);
                r1VarF59.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize15, 1L));
                r1VarF59.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize13, 3L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType10, surfaceConfig$ConfigSize13, 2L, r1VarF59);
                androidx.camera.core.impl.r1 r1VarF60 = androidx.activity.a.f(arrayList19, r1VarF59);
                r1VarF60.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize15, 1L));
                r1VarF60.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType9, surfaceConfig$ConfigSize13, 3L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType10, surfaceConfig$ConfigSize13, 2L, r1VarF60);
                androidx.camera.core.impl.r1 r1VarF61 = androidx.activity.a.f(arrayList19, r1VarF60);
                r1VarF61.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType8, surfaceConfig$ConfigSize15, 1L));
                r1VarF61.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType9, surfaceConfig$ConfigSize15, 1L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType10, surfaceConfig$ConfigSize14, 2L, r1VarF61);
                arrayList19.add(r1VarF61);
                arrayList18.addAll(arrayList19);
            }
            androidx.camera.camera2.internal.compat.l lVar = this.f1104k;
            if (Build.VERSION.SDK_INT < 33 || (iArr = (int[]) lVar.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) == null || iArr.length == 0) {
                z = false;
                break;
            }
            int length = iArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    z = false;
                    break;
                } else {
                    if (iArr[i5] == 2) {
                        z = true;
                        break;
                    }
                    i5++;
                }
            }
            if (z && Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList20 = this.f1097d;
                ArrayList arrayList21 = new ArrayList();
                androidx.camera.core.impl.r1 r1Var19 = new androidx.camera.core.impl.r1();
                SurfaceConfig$ConfigType surfaceConfig$ConfigType11 = SurfaceConfig$ConfigType.PRIV;
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize16 = SurfaceConfig$ConfigSize.s1440p;
                r1Var19.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType11, surfaceConfig$ConfigSize16));
                arrayList21.add(r1Var19);
                androidx.camera.core.impl.r1 r1Var20 = new androidx.camera.core.impl.r1();
                SurfaceConfig$ConfigType surfaceConfig$ConfigType12 = SurfaceConfig$ConfigType.YUV;
                r1Var20.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize16));
                arrayList21.add(r1Var20);
                androidx.camera.core.impl.r1 r1Var21 = new androidx.camera.core.impl.r1();
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType11, surfaceConfig$ConfigSize16, 0L, r1Var21);
                SurfaceConfig$ConfigType surfaceConfig$ConfigType13 = SurfaceConfig$ConfigType.JPEG;
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize17 = SurfaceConfig$ConfigSize.MAXIMUM;
                r1Var21.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType13, surfaceConfig$ConfigSize17));
                arrayList21.add(r1Var21);
                androidx.camera.core.impl.r1 r1Var22 = new androidx.camera.core.impl.r1();
                r1Var22.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize16, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType13, surfaceConfig$ConfigSize17, 0L, r1Var22);
                androidx.camera.core.impl.r1 r1VarF62 = androidx.activity.a.f(arrayList21, r1Var22);
                r1VarF62.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType11, surfaceConfig$ConfigSize16, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize17, 0L, r1VarF62);
                androidx.camera.core.impl.r1 r1VarF63 = androidx.activity.a.f(arrayList21, r1VarF62);
                r1VarF63.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize16, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize17, 0L, r1VarF63);
                androidx.camera.core.impl.r1 r1VarF64 = androidx.activity.a.f(arrayList21, r1VarF63);
                SurfaceConfig$ConfigSize surfaceConfig$ConfigSize18 = SurfaceConfig$ConfigSize.PREVIEW;
                r1VarF64.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType11, surfaceConfig$ConfigSize18, 0L));
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType11, surfaceConfig$ConfigSize16, 0L, r1VarF64);
                androidx.camera.core.impl.r1 r1VarF65 = androidx.activity.a.f(arrayList21, r1VarF64);
                androidx.appcompat.widget.a1.w(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize18, 0L, r1VarF65);
                r1VarF65.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType11, surfaceConfig$ConfigSize16));
                arrayList21.add(r1VarF65);
                androidx.camera.core.impl.r1 r1Var23 = new androidx.camera.core.impl.r1();
                r1Var23.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType11, surfaceConfig$ConfigSize18));
                r1Var23.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize16));
                androidx.camera.core.impl.r1 r1VarF66 = androidx.activity.a.f(arrayList21, r1Var23);
                r1VarF66.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize18));
                r1VarF66.a(androidx.camera.core.impl.h.a(surfaceConfig$ConfigType12, surfaceConfig$ConfigSize16));
                arrayList21.add(r1VarF66);
                arrayList20.addAll(arrayList21);
            }
            b();
        } catch (CameraAccessExceptionCompat e3) {
            throw new CameraUnavailableException(e3);
        }
    }

    public static Size c(StreamConfigurationMap streamConfigurationMap, int i2, boolean z) {
        Size[] highResolutionOutputSizes;
        Size[] outputSizes = i2 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i2);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        androidx.camera.core.impl.utils.d dVar = new androidx.camera.core.impl.utils.d(false);
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), dVar);
        Size size2 = androidx.camera.core.internal.utils.b.f1684a;
        if (z && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i2)) != null && highResolutionOutputSizes.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), dVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), dVar);
    }

    public static int e(Range range, Range range2) {
        in.swiggy.android.feature.logout.a.o((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int f(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public final boolean a(c cVar, List list) {
        List list2;
        HashMap map = this.f1098e;
        if (map.containsKey(cVar)) {
            list2 = (List) map.get(cVar);
        } else {
            ArrayList arrayList = new ArrayList();
            boolean z = cVar.f941d;
            int i2 = cVar.f939a;
            if (!z) {
                int i3 = cVar.b;
                if (i3 == 8) {
                    if (i2 != 1) {
                        ArrayList arrayList2 = this.f1095a;
                        if (i2 != 2) {
                            if (cVar.f940c) {
                                arrayList2 = this.f1097d;
                            }
                            arrayList.addAll(arrayList2);
                        } else {
                            arrayList.addAll(this.b);
                            arrayList.addAll(arrayList2);
                        }
                    } else {
                        list2 = this.f1096c;
                    }
                    map.put(cVar, list2);
                } else if (i3 == 10 && i2 == 0) {
                    arrayList.addAll(this.f1099f);
                }
            } else if (i2 == 0) {
                arrayList.addAll(this.f1100g);
            }
            list2 = arrayList;
            map.put(cVar, list2);
        }
        Iterator it = list2.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 = ((androidx.camera.core.impl.r1) it.next()).c(list) != null;
            if (z2) {
                break;
            }
        }
        return z2;
    }

    public final void b() {
        Size size;
        Size size2;
        Size size3;
        Size sizeE = this.u.e();
        try {
            int i2 = Integer.parseInt(this.f1102i);
            d dVar = this.f1103j;
            CamcorderProfile camcorderProfileF = null;
            CamcorderProfile camcorderProfileF2 = dVar.w(i2, 1) ? dVar.f(i2, 1) : null;
            if (camcorderProfileF2 == null) {
                Size size4 = androidx.camera.core.internal.utils.b.f1685c;
                if (dVar.w(i2, 10)) {
                    camcorderProfileF = dVar.f(i2, 10);
                } else if (dVar.w(i2, 8)) {
                    camcorderProfileF = dVar.f(i2, 8);
                } else if (dVar.w(i2, 12)) {
                    camcorderProfileF = dVar.f(i2, 12);
                } else if (dVar.w(i2, 6)) {
                    camcorderProfileF = dVar.f(i2, 6);
                } else if (dVar.w(i2, 5)) {
                    camcorderProfileF = dVar.f(i2, 5);
                } else if (dVar.w(i2, 4)) {
                    camcorderProfileF = dVar.f(i2, 4);
                }
                if (camcorderProfileF != null) {
                    size2 = new Size(camcorderProfileF.videoFrameWidth, camcorderProfileF.videoFrameHeight);
                } else {
                    size3 = size4;
                }
                this.s = new androidx.camera.core.impl.i(androidx.camera.core.internal.utils.b.b, new HashMap(), sizeE, new HashMap(), size3, new HashMap(), new HashMap());
            }
            size2 = new Size(camcorderProfileF2.videoFrameWidth, camcorderProfileF2.videoFrameHeight);
        } catch (NumberFormatException unused) {
            Size[] outputSizes = ((StreamConfigurationMap) ((in.swiggy.android.mvvm.home.e1) this.f1104k.b().b).f57568a).getOutputSizes(MediaRecorder.class);
            if (outputSizes == null) {
                size = androidx.camera.core.internal.utils.b.f1685c;
            } else {
                Arrays.sort(outputSizes, new androidx.camera.core.impl.utils.d(true));
                int length = outputSizes.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        Size size5 = outputSizes[i3];
                        int width = size5.getWidth();
                        Size size6 = androidx.camera.core.internal.utils.b.f1687e;
                        if (width <= size6.getWidth() && size5.getHeight() <= size6.getHeight()) {
                            size2 = size5;
                            break;
                        }
                        i3++;
                    } else {
                        size = androidx.camera.core.internal.utils.b.f1685c;
                    }
                }
            }
            size2 = size;
            break;
        }
        size3 = size2;
        this.s = new androidx.camera.core.impl.i(androidx.camera.core.internal.utils.b.b, new HashMap(), sizeE, new HashMap(), size3, new HashMap(), new HashMap());
    }

    public final List d(c cVar, List list) {
        androidx.camera.core.impl.c cVar2 = g2.f1089a;
        if (cVar.f939a != 0 || cVar.b != 8) {
            return null;
        }
        Iterator it = this.f1101h.iterator();
        while (it.hasNext()) {
            List listC = ((androidx.camera.core.impl.r1) it.next()).c(list);
            if (listC != null) {
                return listC;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:413:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:414:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:423:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:434:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:567:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:92:0x02ab  */
    public final Pair g(int i2, ArrayList arrayList, HashMap map, boolean z, boolean z2) {
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        HashMap map2;
        HashMap map3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Range range;
        int i5;
        List list;
        HashMap map4;
        HashMap map5;
        HashMap map6;
        String str;
        String str2;
        ArrayList arrayList4;
        List list2;
        h2 h2Var;
        List list3;
        List list4;
        Range range2;
        HashMap map7;
        HashMap map8;
        Range[] rangeArr;
        int i6;
        Range range3;
        List list5;
        ArrayList arrayList5;
        int outputMinFrameDuration;
        Rational rational;
        Size sizeB;
        boolean z5;
        String str3;
        int outputMinFrameDuration2;
        Iterator it;
        ArrayList arrayList6;
        androidx.camera.core.w wVarH;
        Set set;
        Iterator it2;
        androidx.camera.core.w wVar;
        androidx.camera.core.w wVarB;
        Iterator it3;
        androidx.camera.core.w wVar2 = androidx.camera.core.w.f1944c;
        s1 s1Var = this.u;
        s1Var.b = s1Var.a();
        if (this.s == null) {
            b();
        } else {
            Size sizeE = this.u.e();
            androidx.camera.core.impl.i iVar = this.s;
            this.s = new androidx.camera.core.impl.i(iVar.f1473a, iVar.b, sizeE, iVar.f1475d, iVar.f1476e, iVar.f1477f, iVar.f1478g);
        }
        ArrayList<androidx.camera.core.impl.w1> arrayList7 = new ArrayList(map.keySet());
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        Iterator it4 = arrayList7.iterator();
        while (it4.hasNext()) {
            Integer num = (Integer) ((androidx.camera.core.impl.w1) it4.next()).i(androidx.camera.core.impl.w1.z0, 0);
            num.getClass();
            if (!arrayList9.contains(num)) {
                arrayList9.add(num);
            }
        }
        Collections.sort(arrayList9);
        Collections.reverse(arrayList9);
        Iterator it5 = arrayList9.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Integer) it5.next()).intValue();
            for (androidx.camera.core.impl.w1 w1Var : arrayList7) {
                if (iIntValue == ((Integer) w1Var.i(androidx.camera.core.impl.w1.z0, 0)).intValue()) {
                    arrayList8.add(Integer.valueOf(arrayList7.indexOf(w1Var)));
                }
            }
        }
        u1 u1Var = this.x;
        androidx.camera.camera2.internal.compat.params.d dVar = (androidx.camera.camera2.internal.compat.params.d) u1Var.f1239d;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            linkedHashSet.add(((androidx.camera.core.impl.a) it6.next()).f1411d);
        }
        Set setB = ((androidx.camera.camera2.internal.compat.params.c) dVar.f982a).b();
        HashSet hashSet = new HashSet(setB);
        Iterator it7 = linkedHashSet.iterator();
        while (it7.hasNext()) {
            u1.A(hashSet, (androidx.camera.core.w) it7.next(), dVar);
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        Iterator it8 = arrayList8.iterator();
        while (it8.hasNext()) {
            androidx.camera.core.impl.w1 w1Var2 = (androidx.camera.core.impl.w1) arrayList7.get(((Integer) it8.next()).intValue());
            ArrayList arrayList13 = arrayList8;
            androidx.camera.core.w wVar3 = (androidx.camera.core.w) w1Var2.i(androidx.camera.core.impl.o0.j0, wVar2);
            wVar3.getClass();
            if (wVar3.equals(wVar2)) {
                arrayList12.add(w1Var2);
                it3 = it8;
            } else {
                it3 = it8;
                int i7 = wVar3.f1951a;
                int i8 = wVar3.b;
                if (i7 == 2 || ((i7 != 0 && i8 == 0) || (i7 == 0 && i8 != 0))) {
                    arrayList11.add(w1Var2);
                } else {
                    arrayList10.add(w1Var2);
                }
            }
            arrayList8 = arrayList13;
            it8 = it3;
        }
        ArrayList arrayList14 = arrayList8;
        HashMap map9 = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList15 = new ArrayList();
        arrayList15.addAll(arrayList10);
        arrayList15.addAll(arrayList11);
        arrayList15.addAll(arrayList12);
        Iterator it9 = arrayList15.iterator();
        while (true) {
            Object obj = null;
            if (!it9.hasNext()) {
                ArrayList arrayList16 = arrayList7;
                Iterator it10 = arrayList.iterator();
                while (true) {
                    if (!it10.hasNext()) {
                        Iterator it11 = map.keySet().iterator();
                        while (true) {
                            if (!it11.hasNext()) {
                                z3 = false;
                                break;
                            }
                            if (((androidx.camera.core.impl.w1) it11.next()).l() == 4101) {
                            }
                        }
                    } else if (((androidx.camera.core.impl.a) it10.next()).b == 4101) {
                    }
                    z3 = true;
                    break;
                }
                h2 h2Var2 = this;
                String str4 = h2Var2.f1102i;
                Iterator it12 = map9.values().iterator();
                while (true) {
                    if (!it12.hasNext()) {
                        i3 = 8;
                        break;
                    }
                    if (((androidx.camera.core.w) it12.next()).b == 10) {
                        i3 = 10;
                        break;
                    }
                }
                if (i2 != 0 && z3) {
                    throw new IllegalArgumentException(l.q("Camera device id is ", str4, ". Ultra HDR is not currently supported in ", i2 != 1 ? i2 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
                }
                if (i2 != 0 && i3 == 10) {
                    throw new IllegalArgumentException(l.q("Camera device id is ", str4, ". 10 bit dynamic range is not currently supported in ", i2 != 1 ? i2 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
                }
                c cVar = new c(i2, i3, z, z3);
                ArrayList arrayList17 = new ArrayList();
                Iterator it13 = arrayList.iterator();
                while (it13.hasNext()) {
                    arrayList17.add(((androidx.camera.core.impl.a) it13.next()).f1409a);
                }
                androidx.camera.core.impl.utils.d dVar2 = new androidx.camera.core.impl.utils.d(false);
                for (androidx.camera.core.impl.w1 w1Var3 : map.keySet()) {
                    List list6 = (List) map.get(w1Var3);
                    in.swiggy.android.feature.logout.a.j((list6 == null || list6.isEmpty()) ? false : true, "No available output size is found for " + w1Var3 + CLConstants.DOT_SALT_DELIMETER);
                    Size size = (Size) Collections.min(list6, dVar2);
                    int iL = w1Var3.l();
                    arrayList17.add(androidx.camera.core.impl.h.c(cVar.f939a, iL, size, h2Var2.i(iL)));
                }
                HashMap map10 = map;
                boolean zA = h2Var2.a(cVar, arrayList17);
                String str5 = ".  May be attempting to bind too many use cases. Existing surfaces: ";
                String str6 = " New configs: ";
                String str7 = "No supported surface combination is found for camera device - Id : ";
                if (!zA) {
                    androidx.core.view.d2.k("No supported surface combination is found for camera device - Id : ", h2Var2.f1102i, ".  May be attempting to bind too many use cases. Existing surfaces: ", arrayList, " New configs: ", arrayList16);
                    return null;
                }
                Iterator it14 = arrayList.iterator();
                Range rangeIntersect = null;
                while (it14.hasNext()) {
                    Range range4 = ((androidx.camera.core.impl.a) it14.next()).f1414g;
                    if (rangeIntersect == null) {
                        rangeIntersect = range4;
                    } else if (range4 != null) {
                        try {
                            rangeIntersect = rangeIntersect.intersect(range4);
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                Iterator it15 = arrayList14.iterator();
                while (it15.hasNext()) {
                    ArrayList arrayList18 = arrayList16;
                    Range range5 = (Range) ((androidx.camera.core.impl.w1) arrayList18.get(((Integer) it15.next()).intValue())).i(androidx.camera.core.impl.w1.B0, obj);
                    if (rangeIntersect == null) {
                        rangeIntersect = range5;
                    } else if (range5 != null) {
                        try {
                            rangeIntersect = rangeIntersect.intersect(range5);
                        } catch (IllegalArgumentException unused2) {
                        }
                    }
                    arrayList16 = arrayList18;
                    obj = null;
                }
                ArrayList<androidx.camera.core.impl.w1> arrayList19 = arrayList16;
                HashMap map11 = new HashMap();
                Iterator it16 = map10.keySet().iterator();
                while (it16.hasNext()) {
                    androidx.camera.core.impl.w1 w1Var4 = (androidx.camera.core.impl.w1) it16.next();
                    ArrayList arrayList20 = new ArrayList();
                    HashMap map12 = new HashMap();
                    for (Size size2 : (List) map10.get(w1Var4)) {
                        Range range6 = rangeIntersect;
                        int iL2 = w1Var4.l();
                        Iterator it17 = it16;
                        SurfaceConfig$ConfigSize surfaceConfig$ConfigSize = androidx.camera.core.impl.h.c(cVar.f939a, iL2, size2, h2Var2.i(iL2)).b;
                        if (range6 != null) {
                            z5 = zA;
                            try {
                                str3 = str5;
                                try {
                                    outputMinFrameDuration2 = (int) (1.0E9d / ((StreamConfigurationMap) h2Var2.f1104k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(iL2, size2));
                                } catch (Exception unused3) {
                                    outputMinFrameDuration2 = 0;
                                }
                            } catch (Exception unused4) {
                                str3 = str5;
                            }
                        } else {
                            z5 = zA;
                            str3 = str5;
                            outputMinFrameDuration2 = Integer.MAX_VALUE;
                        }
                        Set hashSet2 = (Set) map12.get(surfaceConfig$ConfigSize);
                        if (hashSet2 == null) {
                            hashSet2 = new HashSet();
                            map12.put(surfaceConfig$ConfigSize, hashSet2);
                        }
                        if (!hashSet2.contains(Integer.valueOf(outputMinFrameDuration2))) {
                            arrayList20.add(size2);
                            hashSet2.add(Integer.valueOf(outputMinFrameDuration2));
                        }
                        rangeIntersect = range6;
                        it16 = it17;
                        zA = z5;
                        str5 = str3;
                    }
                    map11.put(w1Var4, arrayList20);
                    map10 = map;
                }
                Range range7 = rangeIntersect;
                boolean z6 = zA;
                String str8 = str5;
                ArrayList arrayList21 = new ArrayList();
                Iterator it18 = arrayList14.iterator();
                while (it18.hasNext()) {
                    androidx.camera.core.impl.w1 w1Var5 = (androidx.camera.core.impl.w1) arrayList19.get(((Integer) it18.next()).intValue());
                    List<Size> list7 = (List) map11.get(w1Var5);
                    int iL3 = w1Var5.l();
                    com.moengage.core.internal.utils.a aVar = h2Var2.v;
                    androidx.camera.camera2.internal.compat.l lVar = h2Var2.f1104k;
                    aVar.getClass();
                    if (((Nexus4AndroidLTargetAspectRatioQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(Nexus4AndroidLTargetAspectRatioQuirk.class)) == null && ((AspectRatioLegacyApi21Quirk) androidx.transition.o.s(lVar).b(AspectRatioLegacyApi21Quirk.class)) == null) {
                        rational = null;
                    } else {
                        Size size3 = (Size) h2Var2.i(256).f1477f.get(256);
                        rational = new Rational(size3.getWidth(), size3.getHeight());
                    }
                    if (rational != null) {
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList23 = new ArrayList();
                        for (Size size4 : list7) {
                            if (androidx.camera.core.impl.utils.b.a(rational, size4)) {
                                arrayList22.add(size4);
                            } else {
                                arrayList23.add(size4);
                            }
                        }
                        arrayList23.addAll(0, arrayList22);
                        list7 = arrayList23;
                    }
                    f.b bVar = h2Var2.w;
                    SurfaceConfig$ConfigType surfaceConfig$ConfigTypeB = androidx.camera.core.impl.h.b(iL3);
                    if (((ExtraCroppingQuirk) bVar.f27420a) != null && (sizeB = ExtraCroppingQuirk.b(surfaceConfig$ConfigTypeB)) != null) {
                        ArrayList arrayList24 = new ArrayList();
                        arrayList24.add(sizeB);
                        for (Size size5 : list7) {
                            if (!size5.equals(sizeB)) {
                                arrayList24.add(size5);
                            }
                        }
                        list7 = arrayList24;
                    }
                    arrayList21.add(list7);
                }
                Iterator it19 = arrayList21.iterator();
                int size6 = 1;
                while (it19.hasNext()) {
                    size6 *= ((List) it19.next()).size();
                }
                if (size6 == 0) {
                    com.google.gson.internal.c.t("Failed to find supported resolutions.");
                    return null;
                }
                ArrayList arrayList25 = new ArrayList();
                for (int i9 = 0; i9 < size6; i9++) {
                    arrayList25.add(new ArrayList());
                }
                int size7 = size6 / ((List) arrayList21.get(0)).size();
                int i10 = size6;
                for (int i11 = 0; i11 < arrayList21.size(); i11++) {
                    List list8 = (List) arrayList21.get(i11);
                    for (int i12 = 0; i12 < size6; i12++) {
                        ((List) arrayList25.get(i12)).add((Size) list8.get((i12 % i10) / size7));
                    }
                    if (i11 < arrayList21.size() - 1) {
                        i10 = size7;
                        size7 /= ((List) arrayList21.get(i11 + 1)).size();
                    }
                }
                HashMap map13 = new HashMap();
                HashMap map14 = new HashMap();
                HashMap map15 = new HashMap();
                HashMap map16 = new HashMap();
                androidx.camera.core.impl.c cVar2 = g2.f1089a;
                Iterator it20 = arrayList.iterator();
                while (true) {
                    if (!it20.hasNext()) {
                        Iterator it21 = arrayList19.iterator();
                        while (true) {
                            if (!it21.hasNext()) {
                                z4 = false;
                                break;
                            }
                            androidx.camera.core.impl.w1 w1Var6 = (androidx.camera.core.impl.w1) it21.next();
                            if (g2.e(w1Var6, w1Var6.x())) {
                            }
                        }
                    } else {
                        androidx.camera.core.impl.a aVar2 = (androidx.camera.core.impl.a) it20.next();
                        if (g2.e(aVar2.f1413f, (UseCaseConfigFactory$CaptureType) aVar2.f1412e.get(0))) {
                        }
                    }
                    z4 = true;
                    break;
                }
                Iterator it22 = arrayList.iterator();
                int iMin = Integer.MAX_VALUE;
                while (it22.hasNext()) {
                    androidx.camera.core.impl.a aVar3 = (androidx.camera.core.impl.a) it22.next();
                    Iterator it23 = it22;
                    boolean z7 = z4;
                    try {
                        outputMinFrameDuration = (int) (1.0E9d / ((StreamConfigurationMap) h2Var2.f1104k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(aVar3.b, aVar3.f1410c));
                    } catch (Exception unused5) {
                        outputMinFrameDuration = 0;
                    }
                    iMin = Math.min(iMin, outputMinFrameDuration);
                    it22 = it23;
                    z4 = z7;
                }
                boolean z8 = z4;
                if (!h2Var2.q || z8) {
                    i4 = iMin;
                    map2 = map15;
                    map3 = map16;
                    arrayList2 = arrayList25;
                    arrayList3 = arrayList14;
                    range = range7;
                    i5 = 0;
                    list = null;
                } else {
                    Iterator it24 = arrayList25.iterator();
                    list = null;
                    while (true) {
                        if (!it24.hasNext()) {
                            arrayList5 = arrayList19;
                            i4 = iMin;
                            map2 = map15;
                            map3 = map16;
                            arrayList2 = arrayList25;
                            arrayList3 = arrayList14;
                            range = range7;
                            break;
                        }
                        h2 h2Var3 = h2Var2;
                        arrayList2 = arrayList25;
                        arrayList3 = arrayList14;
                        range = range7;
                        Pair pairH = h2Var3.h(i2, arrayList, (List) it24.next(), arrayList19, arrayList3, iMin, map15, map16);
                        h2Var2 = h2Var3;
                        map2 = map15;
                        int i13 = iMin;
                        map3 = map16;
                        List listD = h2Var2.d(cVar, (List) pairH.first);
                        if (listD != null) {
                            int i14 = 0;
                            while (true) {
                                if (i14 < listD.size()) {
                                    int i15 = i14;
                                    arrayList5 = arrayList19;
                                    long j2 = ((androidx.camera.core.impl.h) listD.get(i14)).f1458c;
                                    if (map2.containsKey(Integer.valueOf(i15))) {
                                        List list9 = ((androidx.camera.core.impl.a) map2.get(Integer.valueOf(i15))).f1412e;
                                        i4 = i13;
                                        if (g2.c(list9.size() == 1 ? (UseCaseConfigFactory$CaptureType) list9.get(0) : UseCaseConfigFactory$CaptureType.STREAM_SHARING, j2, list9)) {
                                            i14 = i15 + 1;
                                            listD = listD;
                                            i13 = i4;
                                            arrayList19 = arrayList5;
                                        } else {
                                            list = null;
                                        }
                                    } else {
                                        i4 = i13;
                                        if (!map3.containsKey(Integer.valueOf(i15))) {
                                            kotlinx.io.a.d("SurfaceConfig does not map to any use case");
                                            return null;
                                        }
                                        androidx.camera.core.impl.w1 w1Var7 = (androidx.camera.core.impl.w1) map3.get(Integer.valueOf(i15));
                                        if (g2.c(w1Var7.x(), j2, w1Var7.x() == UseCaseConfigFactory$CaptureType.STREAM_SHARING ? (List) ((androidx.camera.core.streamsharing.e) w1Var7).e(androidx.camera.core.streamsharing.e.b) : Collections.EMPTY_LIST)) {
                                            i14 = i15 + 1;
                                            listD = listD;
                                            i13 = i4;
                                            arrayList19 = arrayList5;
                                        } else {
                                            list = null;
                                        }
                                    }
                                } else {
                                    arrayList5 = arrayList19;
                                    i4 = i13;
                                    list = listD;
                                }
                            }
                        } else {
                            arrayList5 = arrayList19;
                            i4 = i13;
                            list = listD;
                        }
                        if (list != null) {
                            if (g2.a(h2Var2.f1104k, list)) {
                                break;
                            }
                            list = null;
                        }
                        map2.clear();
                        map3.clear();
                        map15 = map2;
                        arrayList14 = arrayList3;
                        map16 = map3;
                        range7 = range;
                        iMin = i4;
                        arrayList19 = arrayList5;
                        arrayList25 = arrayList2;
                    }
                    i5 = 0;
                    if (list == null && !z6) {
                        androidx.core.view.d2.k("No supported surface combination is found for camera device - Id : ", h2Var2.f1102i, str8, arrayList, " New configs: ", arrayList5);
                        return null;
                    }
                    arrayList19 = arrayList5;
                }
                Iterator it25 = arrayList2.iterator();
                int i16 = i5;
                int i17 = i16;
                int i18 = Integer.MAX_VALUE;
                int iIntValue2 = Integer.MAX_VALUE;
                List list10 = null;
                List list11 = null;
                while (true) {
                    if (!it25.hasNext()) {
                        map4 = map2;
                        map5 = map3;
                        map6 = map13;
                        str = str6;
                        str2 = str7;
                        arrayList4 = arrayList;
                        list2 = list;
                        h2Var = h2Var2;
                        list3 = list10;
                        list4 = list11;
                        break;
                    }
                    List list12 = (List) it25.next();
                    int i19 = i18;
                    map4 = map2;
                    map5 = map3;
                    str = str6;
                    str2 = str7;
                    int i20 = i4;
                    int i21 = iIntValue2;
                    arrayList4 = arrayList;
                    map6 = map13;
                    list2 = list;
                    h2Var = h2Var2;
                    Pair pairH2 = h2Var.h(i2, arrayList4, list12, arrayList19, arrayList3, i20, null, null);
                    List list13 = (List) pairH2.first;
                    iIntValue2 = ((Integer) pairH2.second).intValue();
                    int i22 = (range == null || i20 <= iIntValue2 || iIntValue2 >= ((Integer) range.getLower()).intValue()) ? 1 : i5;
                    if (i16 == 0 && h2Var.a(cVar, list13)) {
                        list5 = list12;
                        if (i19 != Integer.MAX_VALUE && i19 >= iIntValue2) {
                            i18 = i19;
                        } else {
                            i18 = iIntValue2;
                            list10 = list5;
                        }
                        if (i22 != 0) {
                            i18 = iIntValue2;
                            if (i17 != 0) {
                                iIntValue2 = i21;
                                list4 = list11;
                                list3 = list5;
                                break;
                            }
                            i16 = 1;
                            list10 = list5;
                        }
                    } else {
                        list5 = list12;
                        i18 = i19;
                    }
                    if (list2 != null && i17 == 0 && h2Var.d(cVar, list13) != null) {
                        if (i21 == Integer.MAX_VALUE || i21 < iIntValue2) {
                            i21 = iIntValue2;
                            list11 = list5;
                        }
                        if (i22 != 0) {
                            if (i16 != 0) {
                                list3 = list10;
                                list4 = list5;
                                break;
                            }
                            i17 = 1;
                            list11 = list5;
                        }
                        str6 = str;
                        h2Var2 = h2Var;
                        list = list2;
                        str7 = str2;
                        map13 = map6;
                        map2 = map4;
                        i4 = i20;
                        map3 = map5;
                    }
                    iIntValue2 = i21;
                    str6 = str;
                    h2Var2 = h2Var;
                    list = list2;
                    str7 = str2;
                    map13 = map6;
                    map2 = map4;
                    i4 = i20;
                    map3 = map5;
                }
                if (list3 == null) {
                    throw new IllegalArgumentException(str2 + h2Var.f1102i + " and Hardware level: " + h2Var.f1106m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + arrayList4 + str + arrayList19);
                }
                if (range != null) {
                    range2 = androidx.camera.core.impl.g.f1451f;
                    if (!range.equals(range2) && (rangeArr = (Range[]) h2Var.f1104k.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) != null) {
                        Range range8 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i18)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i18)));
                        int length = rangeArr.length;
                        int iF = i5;
                        Range range9 = range2;
                        int i23 = iF;
                        while (i23 < length) {
                            int i24 = i23;
                            Range range10 = rangeArr[i24];
                            int i25 = length;
                            if (i18 >= ((Integer) range10.getLower()).intValue()) {
                                if (range9.equals(androidx.camera.core.impl.g.f1451f)) {
                                    range9 = range10;
                                }
                                if (range10.equals(range8)) {
                                    range9 = range10;
                                    break;
                                }
                                try {
                                    int iF2 = f(range10.intersect(range8));
                                    if (iF == 0) {
                                        iF = iF2;
                                    } else if (iF2 >= iF) {
                                        try {
                                            range3 = range9;
                                            double dF = f(range9.intersect(range8));
                                            try {
                                                double dF2 = f(range10.intersect(range8));
                                                double dF3 = dF2 / ((double) f(range10));
                                                double dF4 = dF / ((double) f(range3));
                                                if (dF2 > dF) {
                                                    if (dF3 >= 0.5d || dF3 >= dF4) {
                                                        range9 = range10;
                                                    } else {
                                                        range9 = range3;
                                                    }
                                                } else if (dF2 == dF) {
                                                    if (dF3 <= dF4 && (dF3 != dF4 || ((Integer) range10.getLower()).intValue() <= ((Integer) range3.getLower()).intValue())) {
                                                        range9 = range3;
                                                    } else {
                                                        range9 = range10;
                                                    }
                                                } else if (dF4 >= 0.5d || dF3 <= dF4) {
                                                    range9 = range3;
                                                } else {
                                                    range9 = range10;
                                                }
                                                try {
                                                    iF = f(range8.intersect(range9));
                                                    range10 = range9;
                                                } catch (IllegalArgumentException unused6) {
                                                    if (iF == 0) {
                                                        i6 = iF;
                                                        if (e(range10, range8) < e(range9, range8) || (e(range10, range8) == e(range9, range8) && (((Integer) range10.getLower()).intValue() > ((Integer) range9.getUpper()).intValue() || f(range10) < f(range9)))) {
                                                            iF = i6;
                                                        }
                                                        i23 = i24 + 1;
                                                        length = i25;
                                                    } else {
                                                        i6 = iF;
                                                    }
                                                    iF = i6;
                                                    i23 = i24 + 1;
                                                    length = i25;
                                                }
                                            } catch (IllegalArgumentException unused7) {
                                                range9 = range3;
                                                if (iF == 0) {
                                                    i6 = iF;
                                                    if (e(range10, range8) < e(range9, range8)) {
                                                    }
                                                    iF = i6;
                                                    range9 = range10;
                                                    i23 = i24 + 1;
                                                    length = i25;
                                                } else {
                                                    i6 = iF;
                                                }
                                                iF = i6;
                                                i23 = i24 + 1;
                                                length = i25;
                                            }
                                        } catch (IllegalArgumentException unused8) {
                                            range3 = range9;
                                        }
                                    } else {
                                        range10 = range9;
                                    }
                                } catch (IllegalArgumentException unused9) {
                                }
                                range9 = range10;
                            }
                            i23 = i24 + 1;
                            length = i25;
                        }
                        range2 = range9;
                    }
                } else {
                    range2 = null;
                }
                for (androidx.camera.core.impl.w1 w1Var8 : arrayList19) {
                    Range range11 = range2;
                    Size size8 = (Size) list3.get(arrayList3.indexOf(Integer.valueOf(arrayList19.indexOf(w1Var8))));
                    Range range12 = androidx.camera.core.impl.g.f1451f;
                    if (size8 == null) {
                        com.google.gson.internal.c.s("Null resolution");
                        return null;
                    }
                    Range range13 = androidx.camera.core.impl.g.f1451f;
                    if (range13 == null) {
                        com.google.gson.internal.c.s("Null expectedFrameRateRange");
                        return null;
                    }
                    androidx.camera.core.w wVar4 = (androidx.camera.core.w) map9.get(w1Var8);
                    wVar4.getClass();
                    androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
                    androidx.camera.core.impl.c cVar3 = androidx.camera.camera2.impl.b.f903e;
                    if (w1Var8.c(cVar3)) {
                        v0VarJ.r(cVar3, (Long) w1Var8.e(cVar3));
                    }
                    androidx.camera.core.impl.c cVar4 = androidx.camera.core.impl.w1.D0;
                    if (w1Var8.c(cVar4)) {
                        v0VarJ.r(cVar4, (Boolean) w1Var8.e(cVar4));
                    }
                    androidx.camera.core.impl.c cVar5 = androidx.camera.core.impl.n0.b;
                    if (w1Var8.c(cVar5)) {
                        v0VarJ.r(cVar5, (Integer) w1Var8.e(cVar5));
                    }
                    androidx.camera.core.impl.c cVar6 = androidx.camera.core.impl.o0.i0;
                    if (w1Var8.c(cVar6)) {
                        v0VarJ.r(cVar6, (Integer) w1Var8.e(cVar6));
                    }
                    map14.put(w1Var8, new androidx.camera.core.impl.g(size8, wVar4, range11 != null ? range11 : range13, new androidx.camera.camera2.impl.b(v0VarJ, 7), z2));
                    range2 = range11;
                    arrayList3 = arrayList3;
                }
                if (list2 == null || i18 != iIntValue2 || list3.size() != list4.size()) {
                    map7 = map6;
                    break;
                }
                int i26 = i5;
                while (true) {
                    if (i26 >= list3.size()) {
                        map7 = map6;
                        if (!g2.f(h2Var.f1104k, arrayList4, map14, map7)) {
                            int i27 = i5;
                            while (i27 < list2.size()) {
                                long j3 = ((androidx.camera.core.impl.h) list2.get(i27)).f1458c;
                                HashMap map17 = map4;
                                if (map17.containsKey(Integer.valueOf(i27))) {
                                    androidx.camera.core.impl.a aVar4 = (androidx.camera.core.impl.a) map17.get(Integer.valueOf(i27));
                                    androidx.camera.camera2.impl.b bVarB = g2.b(aVar4.f1413f, j3);
                                    if (bVarB != null) {
                                        Size size9 = aVar4.f1410c;
                                        Range range14 = androidx.camera.core.impl.g.f1451f;
                                        if (size9 == null) {
                                            com.google.gson.internal.c.s("Null resolution");
                                            return null;
                                        }
                                        Range range15 = androidx.camera.core.impl.g.f1451f;
                                        if (range15 == null) {
                                            com.google.gson.internal.c.s("Null expectedFrameRateRange");
                                            return null;
                                        }
                                        androidx.camera.core.w wVar5 = aVar4.f1411d;
                                        if (wVar5 == null) {
                                            com.google.gson.internal.c.s("Null dynamicRange");
                                            return null;
                                        }
                                        Range range16 = aVar4.f1414g;
                                        if (range16 != null) {
                                            range15 = range16;
                                        }
                                        map7.put(aVar4, new androidx.camera.core.impl.g(size9, wVar5, range15, bVarB, false));
                                    }
                                    map8 = map5;
                                } else {
                                    map8 = map5;
                                    if (!map8.containsKey(Integer.valueOf(i27))) {
                                        kotlinx.io.a.d("SurfaceConfig does not map to any use case");
                                        return null;
                                    }
                                    androidx.camera.core.impl.w1 w1Var9 = (androidx.camera.core.impl.w1) map8.get(Integer.valueOf(i27));
                                    androidx.camera.core.impl.g gVar = (androidx.camera.core.impl.g) map14.get(w1Var9);
                                    androidx.camera.camera2.impl.b bVarB2 = g2.b(gVar.f1454d, j3);
                                    if (bVarB2 != null) {
                                        androidx.camera.core.imagecapture.k kVarA = gVar.a();
                                        kVarA.b = bVarB2;
                                        map14.put(w1Var9, kVarA.j());
                                    }
                                }
                                i27++;
                                map5 = map8;
                                map4 = map17;
                            }
                            break;
                        }
                        break;
                    }
                    if (!((Size) list3.get(i26)).equals(list4.get(i26))) {
                        map7 = map6;
                        break;
                    }
                    i26++;
                }
                return new Pair(map14, map7);
            }
            androidx.camera.core.impl.w1 w1Var10 = (androidx.camera.core.impl.w1) it9.next();
            androidx.camera.core.w wVar6 = (androidx.camera.core.w) w1Var10.i(androidx.camera.core.impl.o0.j0, wVar2);
            wVar6.getClass();
            String str9 = (String) w1Var10.e(androidx.camera.core.internal.l.J0);
            androidx.camera.core.w wVar7 = wVar2;
            androidx.camera.core.w wVar8 = androidx.camera.core.w.f1945d;
            if (!wVar6.b()) {
                it = it9;
                int i28 = wVar6.f1951a;
                arrayList6 = arrayList7;
                int i29 = wVar6.b;
                if (i28 == 1 && i29 == 0) {
                    if (!hashSet.contains(wVar8)) {
                        set = setB;
                        wVarH = null;
                        break;
                    }
                    wVarH = wVar8;
                    set = setB;
                } else {
                    wVarH = u1.h(wVar6, linkedHashSet, hashSet);
                    set = setB;
                    if (wVarH == null) {
                        wVarH = u1.h(wVar6, linkedHashSet2, hashSet);
                        if (wVarH != null) {
                            in.swiggy.android.instamart_widgets.di.b.s("DynamicRangeResolver", "Resolved dynamic range for use case " + str9 + " from concurrently bound use case.\n" + wVar6 + "\n->\n" + wVarH);
                        } else if (u1.g(wVar6, wVar8, hashSet)) {
                            in.swiggy.android.instamart_widgets.di.b.s("DynamicRangeResolver", "Resolved dynamic range for use case " + str9 + " to no compatible HDR dynamic ranges.\n" + wVar6 + "\n->\n" + wVar8);
                            wVarH = wVar8;
                        } else if (i28 == 2 && (i29 == 10 || i29 == 0)) {
                            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                            if (Build.VERSION.SDK_INT >= 33) {
                                wVarB = t1.b((androidx.camera.camera2.internal.compat.l) u1Var.f1238c);
                                if (wVarB != null) {
                                    linkedHashSet3.add(wVarB);
                                }
                            } else {
                                wVarB = null;
                            }
                            linkedHashSet3.add(androidx.camera.core.w.f1946e);
                            wVarH = u1.h(wVar6, linkedHashSet3, hashSet);
                            if (wVarH == null) {
                                it2 = hashSet.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        wVarH = null;
                                        break;
                                    }
                                    wVar = (androidx.camera.core.w) it2.next();
                                    Iterator it26 = it2;
                                    in.swiggy.android.feature.logout.a.o(wVar.b(), "Candidate dynamic range must be fully specified.");
                                    if (!wVar.equals(wVar8)) {
                                        in.swiggy.android.instamart_widgets.di.b.s("DynamicRangeResolver", "Resolved dynamic range for use case " + str9 + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + wVar6 + "\n->\n" + wVar);
                                        wVarH = wVar;
                                        break;
                                    }
                                    it2 = it26;
                                }
                            } else {
                                StringBuilder sbW = defpackage.w.w("Resolved dynamic range for use case ", str9, " from ", wVarH.equals(wVarB) ? "recommended" : "required", " 10-bit supported dynamic range.\n");
                                sbW.append(wVar6);
                                sbW.append("\n->\n");
                                sbW.append(wVarH);
                                in.swiggy.android.instamart_widgets.di.b.s("DynamicRangeResolver", sbW.toString());
                            }
                        } else {
                            it2 = hashSet.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    wVarH = null;
                                    break;
                                }
                                wVar = (androidx.camera.core.w) it2.next();
                                Iterator it27 = it2;
                                in.swiggy.android.feature.logout.a.o(wVar.b(), "Candidate dynamic range must be fully specified.");
                                if (!wVar.equals(wVar8) && u1.f(wVar6, wVar)) {
                                    in.swiggy.android.instamart_widgets.di.b.s("DynamicRangeResolver", "Resolved dynamic range for use case " + str9 + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + wVar6 + "\n->\n" + wVar);
                                    wVarH = wVar;
                                    break;
                                }
                                it2 = it27;
                            }
                        }
                    } else {
                        in.swiggy.android.instamart_widgets.di.b.s("DynamicRangeResolver", "Resolved dynamic range for use case " + str9 + " from existing attached surface.\n" + wVar6 + "\n->\n" + wVarH);
                    }
                }
            } else {
                if (!hashSet.contains(wVar6)) {
                    arrayList6 = arrayList7;
                    set = setB;
                    it = it9;
                    wVarH = null;
                    break;
                }
                arrayList6 = arrayList7;
                set = setB;
                it = it9;
                wVarH = wVar6;
            }
            if (wVarH == null) {
                String str10 = (String) w1Var10.e(androidx.camera.core.internal.l.J0);
                String strJoin = TextUtils.join("\n  ", set);
                String strJoin2 = TextUtils.join("\n  ", hashSet);
                StringBuilder sb = new StringBuilder("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  ");
                sb.append(str10);
                sb.append("\nRequested dynamic range:\n  ");
                sb.append(wVar6);
                sb.append("\nSupported dynamic ranges:\n  ");
                com.google.gson.internal.c.t(defpackage.w.p(sb, strJoin, "\nConstrained set of concurrent dynamic ranges:\n  ", strJoin2));
                return null;
            }
            u1.A(hashSet, wVarH, dVar);
            map9.put(w1Var10, wVarH);
            if (!linkedHashSet.contains(wVarH)) {
                linkedHashSet2.add(wVarH);
            }
            setB = set;
            wVar2 = wVar7;
            it9 = it;
            arrayList7 = arrayList6;
        }
    }

    public final Pair h(int i2, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i3, HashMap map, HashMap map2) {
        int outputMinFrameDuration;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.a aVar = (androidx.camera.core.impl.a) it.next();
            arrayList4.add(aVar.f1409a);
            if (map != null) {
                map.put(Integer.valueOf(arrayList4.size() - 1), aVar);
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            Size size = (Size) list.get(i4);
            androidx.camera.core.impl.w1 w1Var = (androidx.camera.core.impl.w1) arrayList2.get(((Integer) arrayList3.get(i4)).intValue());
            int iL = w1Var.l();
            arrayList4.add(androidx.camera.core.impl.h.c(i2, iL, size, i(iL)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList4.size() - 1), w1Var);
            }
            try {
                outputMinFrameDuration = (int) (1.0E9d / ((StreamConfigurationMap) this.f1104k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(w1Var.l(), size));
            } catch (Exception unused) {
                outputMinFrameDuration = 0;
            }
            i3 = Math.min(i3, outputMinFrameDuration);
        }
        return new Pair(arrayList4, Integer.valueOf(i3));
    }

    public final androidx.camera.core.impl.i i(int i2) {
        StreamConfigurationMap streamConfigurationMap;
        Integer numValueOf = Integer.valueOf(i2);
        ArrayList arrayList = this.t;
        if (!arrayList.contains(numValueOf)) {
            j(this.s.b, androidx.camera.core.internal.utils.b.f1686d, i2);
            j(this.s.f1475d, androidx.camera.core.internal.utils.b.f1688f, i2);
            HashMap map = this.s.f1477f;
            androidx.camera.camera2.internal.compat.l lVar = this.f1104k;
            Size sizeC = c((StreamConfigurationMap) ((in.swiggy.android.mvvm.home.e1) lVar.b().b).f57568a, i2, true);
            if (sizeC != null) {
                map.put(Integer.valueOf(i2), sizeC);
            }
            HashMap map2 = this.s.f1478g;
            if (Build.VERSION.SDK_INT >= 31 && this.r && (streamConfigurationMap = (StreamConfigurationMap) lVar.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) != null) {
                map2.put(Integer.valueOf(i2), c(streamConfigurationMap, i2, true));
            }
            arrayList.add(Integer.valueOf(i2));
        }
        return this.s;
    }

    public final void j(HashMap map, Size size, int i2) {
        if (this.p) {
            Size sizeC = c((StreamConfigurationMap) ((in.swiggy.android.mvvm.home.e1) this.f1104k.b().b).f57568a, i2, false);
            Integer numValueOf = Integer.valueOf(i2);
            if (sizeC != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeC), new androidx.camera.core.impl.utils.d(false));
            }
            map.put(numValueOf, size);
        }
    }
}
