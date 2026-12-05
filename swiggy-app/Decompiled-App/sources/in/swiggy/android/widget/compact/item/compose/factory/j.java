package in.swiggy.android.widget.compact.item.compose.factory;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaCodec;
import android.os.HandlerThread;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.imagecapture.o;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.platform.h0;
import androidx.compose.ui.platform.y0;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.measurement.internal.w;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.moengage.core.internal.model.t;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.b7;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.m7;
import com.swiggy.android.dw.schema.properties.y6;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.mvvm.home.viewmodel.s;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.api.BaseException;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4ActualPricePosition;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.v;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.y;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.z;
import in.swiggy.dls.componentkit.highlights.ui.BaseHighlightsComponent;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ViewTypeConfig;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import okio.ByteString;
import okio.b0;
import okio.c0;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.camera.core.impl.utils.futures.c, y0, x, com.google.android.exoplayer2.mediacodec.j, com.swiggy.android.dw.schema.mutator.a, in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.dls.imageloading.f, u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f69686d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69687a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f69688c;

    public j(byte b, int i2) {
        this.f69687a = i2;
        switch (i2) {
            case 9:
                this.b = new ArrayList();
                this.f69688c = new com.google.android.material.internal.g();
                break;
            case 10:
                this.b = new ArrayList();
                this.f69688c = new ArrayList();
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006e, TryCatch #0 {IOException -> 0x006e, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
    public static j m(String... strArr) {
        String str;
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            okio.f fVar = new okio.f();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                String str2 = strArr[i2];
                String[] strArr2 = com.airbnb.lottie.parser.moshi.a.f14492e;
                fVar.V(34);
                int length = str2.length();
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    char cCharAt = str2.charAt(i4);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i3 < i4) {
                                fVar.k0(i3, i4, str2);
                            }
                            fVar.l0(str);
                            i3 = i4 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i3 < i4) {
                            fVar.k0(i3, i4, str2);
                        }
                        fVar.l0(str);
                        i3 = i4 + 1;
                    }
                }
                if (i3 < length) {
                    fVar.k0(i3, length, str2);
                }
                fVar.V(34);
                fVar.readByte();
                byteStringArr[i2] = fVar.m0(fVar.b);
            }
            String[] strArr3 = (String[]) strArr.clone();
            int i5 = c0.f88817c;
            return new j(5, strArr3, b0.d(byteStringArr));
        } catch (IOException e2) {
            kotlinx.io.a.d(e2);
            return null;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ((ShapeableImageView) this.b).setImageDrawable(new ColorDrawable(((BaseHighlightsComponent) this.f69688c).getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_grey_d7d7e0)));
    }

    @Override // androidx.compose.ui.platform.y0
    public void a(View view, float[] fArr) {
        n0.d(fArr);
        s(view, fArr);
    }

    public void b() {
        ((ArrayList) this.b).add("kyc_helper_dfm");
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        in.swiggy.android.discovery.permissions.pushnotification.d dVar = (in.swiggy.android.discovery.permissions.pushnotification.d) this.b;
        in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a) this.f69688c;
        dVar.a(aVar.c(), false);
        in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f42303i;
        if (aVar2 != null) {
            aVar2.d(aVar2.t(dVar.f42304j, "click-swiggy-allow-notification", aVar.c(), 9999));
        }
    }

    public void d(ValueAnimator valueAnimator) {
        w wVar = new w(13);
        valueAnimator.addListener((com.google.android.material.internal.g) this.f69688c);
        ((ArrayList) this.b).add(wVar);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        in.swiggy.android.discovery.permissions.pushnotification.d dVar = (in.swiggy.android.discovery.permissions.pushnotification.d) this.b;
        in.swiggy.android.analytics.interfaces.a aVar = dVar.f42303i;
        if (aVar != null) {
            aVar.d(aVar.t(dVar.f42304j, "click-swiggy-dont-allow-notification", ((in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a) this.f69688c).c(), 9999));
        }
    }

    public in.swiggy.android.widget.compact.item.v2.compose.factory.j f() {
        return new in.swiggy.android.widget.compact.item.v2.compose.factory.j(this);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0236  */
    /* JADX WARN: Code duplicated, block: B:148:0x023c  */
    /* JADX WARN: Code duplicated, block: B:152:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0255  */
    /* JADX WARN: Code duplicated, block: B:158:0x025c  */
    /* JADX WARN: Code duplicated, block: B:160:0x025f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0262  */
    /* JADX WARN: Code duplicated, block: B:163:0x0264  */
    /* JADX WARN: Code duplicated, block: B:164:0x026d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0276  */
    /* JADX WARN: Code duplicated, block: B:167:0x0280  */
    /* JADX WARN: Code duplicated, block: B:168:0x0286 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0288  */
    /* JADX WARN: Code duplicated, block: B:171:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:174:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:180:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:182:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:192:0x02fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:194:0x0300  */
    /* JADX WARN: Code duplicated, block: B:196:0x0304  */
    /* JADX WARN: Code duplicated, block: B:198:0x030a  */
    /* JADX WARN: Code duplicated, block: B:203:0x0324  */
    /* JADX WARN: Code duplicated, block: B:205:0x0327  */
    /* JADX WARN: Code duplicated, block: B:206:0x0329  */
    /* JADX WARN: Code duplicated, block: B:207:0x0332  */
    /* JADX WARN: Code duplicated, block: B:210:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x0347  */
    /* JADX WARN: Code duplicated, block: B:215:0x034a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x036b  */
    /* JADX WARN: Code duplicated, block: B:232:0x037d  */
    /* JADX WARN: Code duplicated, block: B:233:0x0386  */
    /* JADX WARN: Code duplicated, block: B:235:0x0389  */
    /* JADX WARN: Code duplicated, block: B:236:0x0391  */
    /* JADX WARN: Code duplicated, block: B:239:0x039a  */
    /* JADX WARN: Code duplicated, block: B:240:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:243:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:244:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:246:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:247:0x03bf  */
    public int g(in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar, int i2, boolean z) {
        int iD;
        int i3;
        int iD2;
        boolean z2;
        boolean z3;
        int i4;
        float f2;
        boolean z4;
        int i5;
        int iB;
        float f3;
        float f4;
        int iC;
        int iC2;
        int i6;
        int iC3;
        int iB2;
        int i7;
        boolean z5;
        boolean z6;
        float f5;
        String str;
        float f6;
        int iC4;
        int iC5;
        int iB3;
        String str2;
        int iB4;
        boolean z7;
        int iC6;
        int iB5;
        float f7;
        float f8;
        int iB6;
        int iC7;
        int iB7;
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) this.b;
        z zVar = jVar.f72641e;
        a0 a0Var = jVar.f72648l;
        kotlinx.collections.immutable.b bVar = jVar.n;
        if (zVar.f72730a.length() == 0) {
            iD = 0;
        } else {
            iD = r.d(r(zVar.f72730a, i2, z ? 14.0f : 13.0f, Font.DLSGilroyMedium, -0.016923336f), 1, 3);
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.w wVar = jVar.p;
        if (wVar == null || wVar.f72705e || wVar.f72702a.length() == 0) {
            i3 = iD;
            iD2 = 0;
        } else {
            i3 = iD;
            iD2 = r.d(r(wVar.f72702a, i2 - p(10.0f), z ? 11.0f : 10.0f, Font.DLSGilroyBold, 0.030048078f), 1, 2);
        }
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        float fT = bVar2.t();
        String str3 = jVar.f72642f.b;
        boolean z8 = str3 == null || StringsKt.T(str3);
        boolean z9 = zVar.b || zVar.f72731c || !jVar.f72649m.isEmpty();
        y yVar = jVar.f72643g;
        boolean z10 = jVar.t;
        boolean zIsEmpty = jVar.o.isEmpty();
        String str4 = jVar.q;
        boolean z11 = str4 == null || StringsKt.T(str4);
        String str5 = a0Var != null ? a0Var.f72619a : null;
        boolean z12 = str5 == null || StringsKt.T(str5);
        String str6 = a0Var != null ? a0Var.f72620c : null;
        boolean z13 = str6 == null || StringsKt.T(str6);
        if (bVar.isEmpty()) {
            z2 = z8;
            z3 = z9;
            i4 = 0;
        } else {
            TextPaint textPaint = new TextPaint();
            z2 = z8;
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(bVar2.t() * (z ? 11.0f : 10.0f));
            textPaint.setTypeface(((in.swiggy.android.commonsui.view.fonts.d) this.f69688c).a(Font.DLSGilroyBold));
            textPaint.setLetterSpacing(0.030048078f);
            Iterator it = bVar.iterator();
            int i8 = 1;
            int i9 = 0;
            while (it.hasNext()) {
                Iterator it2 = it;
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.x xVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.x) it.next();
                boolean z14 = z9;
                if (xVar.f72717g) {
                    f2 = 12.0f;
                } else {
                    f2 = z ? 8.0f : 9.0f;
                }
                int iP = p(f2) + kotlin.math.c.b(textPaint.measureText(xVar.b));
                int iP2 = iP + (i9 == 0 ? 0 : p(4.0f));
                if (i9 <= 0 || i9 + iP2 <= i2) {
                    i9 += iP2;
                } else {
                    i8++;
                    i9 = iP;
                }
                z9 = z14;
                it = it2;
            }
            z3 = z9;
            i4 = i8 > 2 ? 2 : i8;
        }
        if (!bVar.isEmpty()) {
            Iterator<E> it3 = bVar.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z4 = false;
                    break;
                }
                if (((in.swiggy.android.widget.grid.open.item.v4.compose.kit.x) it3.next()).f72717g) {
                    z4 = true;
                    break;
                }
            }
        } else {
            z4 = false;
            break;
        }
        yVar.getClass();
        v vVar = yVar.f72728l;
        String str7 = yVar.f72719c;
        String str8 = yVar.b;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.r rVar = yVar.f72727k;
        boolean z15 = z4;
        String str9 = yVar.f72718a;
        if (vVar == null && !yVar.f72729m) {
            if (rVar != null) {
                i5 = i4;
                if (rVar.f72688e) {
                }
                if (str7 != null || StringsKt.T(str7)) {
                    f3 = 12.0f;
                    f4 = 11.0f;
                    iC = 0;
                } else {
                    f3 = 12.0f;
                    f4 = 11.0f;
                    iC = androidx.camera.core.c.C(fT, 11.0f, 12.0f, z);
                }
                if (zIsEmpty || !z11) {
                    iC2 = androidx.camera.core.c.C(fT, f4, f3, z);
                } else {
                    iC2 = 0;
                }
                i6 = i3;
                if (i6 == 1) {
                    iC3 = androidx.camera.core.c.C(fT, 17.0f, 18.0f, z);
                } else if (i6 == 2) {
                    iC3 = androidx.camera.core.c.C(fT, 33.0f, 35.0f, z);
                } else if (i6 != 3) {
                    iC3 = 0;
                } else {
                    iC3 = androidx.camera.core.c.C(fT, 49.0f, 52.0f, z);
                }
                if (i5 <= 0) {
                    z11 = z11;
                    i7 = 0;
                } else {
                    if (z15) {
                        iB2 = (kotlin.math.c.b(19.0f * fT) * i5) + kotlin.math.c.b(4.0f * fT);
                    } else {
                        iB2 = (kotlin.math.c.b(9.0f * fT) + androidx.camera.core.c.C(fT, 12.0f, 13.0f, z)) * i5;
                    }
                    i7 = iB2;
                }
                if (wVar != 0) {
                    z5 = z13;
                    z6 = wVar.f72705e;
                    if (wVar == 0) {
                        f5 = 6.0f;
                        if (!z6 && !StringsKt.T(wVar.f72702a) && (str2 = wVar.f72706f) != null && !StringsKt.T(str2)) {
                            iB3 = kotlin.math.c.b(24.0f * fT) + kotlin.math.c.b(6.0f * fT);
                            wVar = wVar;
                        } else if (!z6) {
                            str = wVar.b;
                            if (str != null || StringsKt.T(str)) {
                                f6 = 12.0f;
                                iC4 = 0;
                            } else {
                                f6 = 12.0f;
                                iC4 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                            }
                            if (iD2 == 1) {
                                iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                            } else if (iD2 != 2) {
                                iC5 = 0;
                            } else {
                                iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                            }
                            iB3 = iC4 + iC5;
                        }
                        if (wVar != null || z6) {
                            iB4 = 0;
                        } else {
                            iB4 = kotlin.math.c.b(5.0f * fT);
                        }
                        if (!zIsEmpty && z11 && ((str9 == null || StringsKt.T(str9)) && ((str8 == null || StringsKt.T(str8)) && ((str7 == null || StringsKt.T(str7)) && rVar == null && vVar == null)))) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        int iB8 = kotlin.math.c.b(i2 * 1.1743f);
                        int iB9 = kotlin.math.c.b(f5 * fT);
                        if (z2) {
                            iC6 = 0;
                        } else {
                            iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                        }
                        if (z3) {
                            iB5 = kotlin.math.c.b(23.0f * fT);
                        } else {
                            iB5 = 0;
                        }
                        f7 = 2.0f * fT;
                        int iB10 = kotlin.math.c.b(f7);
                        if (z12) {
                            f8 = 12.0f;
                            iB6 = 0;
                        } else {
                            f8 = 12.0f;
                            iB6 = kotlin.math.c.b(12.0f * fT);
                        }
                        if (z5) {
                            iC7 = 0;
                        } else {
                            iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
                        }
                        if (z7) {
                            iB7 = kotlin.math.c.b(f7);
                        } else {
                            iB7 = 0;
                        }
                        return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB10, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB8 + iB9, iC2), i7) + iB7;
                    }
                    f5 = 6.0f;
                    iB3 = 0;
                    if (wVar != null) {
                        iB4 = 0;
                    } else {
                        iB4 = 0;
                    }
                    if (!zIsEmpty) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    int iB11 = kotlin.math.c.b(i2 * 1.1743f);
                    int iB12 = kotlin.math.c.b(f5 * fT);
                    if (z2) {
                        iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                    } else {
                        iC6 = 0;
                    }
                    if (z3) {
                        iB5 = kotlin.math.c.b(23.0f * fT);
                    } else {
                        iB5 = 0;
                    }
                    f7 = 2.0f * fT;
                    int iB13 = kotlin.math.c.b(f7);
                    if (z12) {
                        f8 = 12.0f;
                        iB6 = kotlin.math.c.b(12.0f * fT);
                    } else {
                        f8 = 12.0f;
                        iB6 = 0;
                    }
                    if (z5) {
                        iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
                    } else {
                        iC7 = 0;
                    }
                    if (z7) {
                        iB7 = kotlin.math.c.b(f7);
                    } else {
                        iB7 = 0;
                    }
                    return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB13, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB11 + iB12, iC2), i7) + iB7;
                }
                z5 = z13;
                if (wVar == 0) {
                    f5 = 6.0f;
                    if (!z6) {
                        if (!z6) {
                            str = wVar.b;
                            if (str != null) {
                                f6 = 12.0f;
                                iC4 = 0;
                            } else {
                                f6 = 12.0f;
                                iC4 = 0;
                            }
                            if (iD2 == 1) {
                                iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                            } else if (iD2 != 2) {
                                iC5 = 0;
                            } else {
                                iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                            }
                            iB3 = iC4 + iC5;
                        }
                    } else if (!z6) {
                        str = wVar.b;
                        if (str != null) {
                            f6 = 12.0f;
                            iC4 = 0;
                        } else {
                            f6 = 12.0f;
                            iC4 = 0;
                        }
                        if (iD2 == 1) {
                            iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                        } else if (iD2 != 2) {
                            iC5 = 0;
                        } else {
                            iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                        }
                        iB3 = iC4 + iC5;
                    }
                    if (wVar != null) {
                        iB4 = 0;
                    } else {
                        iB4 = 0;
                    }
                    if (!zIsEmpty) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    int iB14 = kotlin.math.c.b(i2 * 1.1743f);
                    int iB15 = kotlin.math.c.b(f5 * fT);
                    if (z2) {
                        iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                    } else {
                        iC6 = 0;
                    }
                    if (z3) {
                        iB5 = kotlin.math.c.b(23.0f * fT);
                    } else {
                        iB5 = 0;
                    }
                    f7 = 2.0f * fT;
                    int iB16 = kotlin.math.c.b(f7);
                    if (z12) {
                        f8 = 12.0f;
                        iB6 = kotlin.math.c.b(12.0f * fT);
                    } else {
                        f8 = 12.0f;
                        iB6 = 0;
                    }
                    if (z5) {
                        iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
                    } else {
                        iC7 = 0;
                    }
                    if (z7) {
                        iB7 = kotlin.math.c.b(f7);
                    } else {
                        iB7 = 0;
                    }
                    return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB16, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB14 + iB15, iC2), i7) + iB7;
                }
                f5 = 6.0f;
                iB3 = 0;
                if (wVar != null) {
                    iB4 = 0;
                } else {
                    iB4 = 0;
                }
                if (!zIsEmpty) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                int iB17 = kotlin.math.c.b(i2 * 1.1743f);
                int iB18 = kotlin.math.c.b(f5 * fT);
                if (z2) {
                    iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                } else {
                    iC6 = 0;
                }
                if (z3) {
                    iB5 = kotlin.math.c.b(23.0f * fT);
                } else {
                    iB5 = 0;
                }
                f7 = 2.0f * fT;
                int iB19 = kotlin.math.c.b(f7);
                if (z12) {
                    f8 = 12.0f;
                    iB6 = kotlin.math.c.b(12.0f * fT);
                } else {
                    f8 = 12.0f;
                    iB6 = 0;
                }
                if (z5) {
                    iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
                } else {
                    iC7 = 0;
                }
                if (z7) {
                    iB7 = kotlin.math.c.b(f7);
                } else {
                    iB7 = 0;
                }
                return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB19, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB17 + iB18, iC2), i7) + iB7;
            }
            i5 = i4;
            if (rVar == null) {
                int iC8 = (str9 == null || StringsKt.T(str9)) ? 0 : androidx.camera.core.c.C(fT, 21.0f, 22.0f, z);
                int iC9 = (str8 == null || StringsKt.T(str8)) ? 0 : androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                int iMax = Math.max(Math.max(iC8, iC9), (!z10 || str9 == null || StringsKt.T(str9)) ? 0 : kotlin.math.c.b(22.0f * fT));
                if (yVar.f72720d != OpenItemV4ActualPricePosition.BELOW) {
                    iC9 = 0;
                }
                iB = iC9 + iMax + (iMax > 0 ? kotlin.math.c.b(2.0f * fT) : 0);
            }
            if (str7 != null) {
                f3 = 12.0f;
                f4 = 11.0f;
                iC = 0;
            } else {
                f3 = 12.0f;
                f4 = 11.0f;
                iC = 0;
            }
            if (zIsEmpty) {
                iC2 = androidx.camera.core.c.C(fT, f4, f3, z);
            } else {
                iC2 = androidx.camera.core.c.C(fT, f4, f3, z);
            }
            i6 = i3;
            if (i6 == 1) {
                iC3 = androidx.camera.core.c.C(fT, 17.0f, 18.0f, z);
            } else if (i6 == 2) {
                iC3 = androidx.camera.core.c.C(fT, 33.0f, 35.0f, z);
            } else if (i6 != 3) {
                iC3 = 0;
            } else {
                iC3 = androidx.camera.core.c.C(fT, 49.0f, 52.0f, z);
            }
            if (i5 <= 0) {
                z11 = z11;
                i7 = 0;
            } else {
                if (z15) {
                    iB2 = (kotlin.math.c.b(19.0f * fT) * i5) + kotlin.math.c.b(4.0f * fT);
                } else {
                    iB2 = (kotlin.math.c.b(9.0f * fT) + androidx.camera.core.c.C(fT, 12.0f, 13.0f, z)) * i5;
                }
                i7 = iB2;
            }
            if (wVar != 0) {
                z5 = z13;
                if (wVar.f72705e) {
                }
                if (wVar == 0) {
                    f5 = 6.0f;
                    if (!z6) {
                        if (!z6) {
                            str = wVar.b;
                            if (str != null) {
                                f6 = 12.0f;
                                iC4 = 0;
                            } else {
                                f6 = 12.0f;
                                iC4 = 0;
                            }
                            if (iD2 == 1) {
                                iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                            } else if (iD2 != 2) {
                                iC5 = 0;
                            } else {
                                iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                            }
                            iB3 = iC4 + iC5;
                        }
                    } else if (!z6) {
                        str = wVar.b;
                        if (str != null) {
                            f6 = 12.0f;
                            iC4 = 0;
                        } else {
                            f6 = 12.0f;
                            iC4 = 0;
                        }
                        if (iD2 == 1) {
                            iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                        } else if (iD2 != 2) {
                            iC5 = 0;
                        } else {
                            iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                        }
                        iB3 = iC4 + iC5;
                    }
                    if (wVar != null) {
                        iB4 = 0;
                    } else {
                        iB4 = 0;
                    }
                    if (!zIsEmpty) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    int iB110 = kotlin.math.c.b(i2 * 1.1743f);
                    int iB111 = kotlin.math.c.b(f5 * fT);
                    if (z2) {
                        iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                    } else {
                        iC6 = 0;
                    }
                    if (z3) {
                        iB5 = kotlin.math.c.b(23.0f * fT);
                    } else {
                        iB5 = 0;
                    }
                    f7 = 2.0f * fT;
                    int iB112 = kotlin.math.c.b(f7);
                    if (z12) {
                        f8 = 12.0f;
                        iB6 = kotlin.math.c.b(12.0f * fT);
                    } else {
                        f8 = 12.0f;
                        iB6 = 0;
                    }
                    if (z5) {
                        iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
                    } else {
                        iC7 = 0;
                    }
                    if (z7) {
                        iB7 = kotlin.math.c.b(f7);
                    } else {
                        iB7 = 0;
                    }
                    return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB112, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB110 + iB111, iC2), i7) + iB7;
                }
                f5 = 6.0f;
                iB3 = 0;
                if (wVar != null) {
                    iB4 = 0;
                } else {
                    iB4 = 0;
                }
                if (!zIsEmpty) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                int iB113 = kotlin.math.c.b(i2 * 1.1743f);
                int iB114 = kotlin.math.c.b(f5 * fT);
                if (z2) {
                    iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                } else {
                    iC6 = 0;
                }
                if (z3) {
                    iB5 = kotlin.math.c.b(23.0f * fT);
                } else {
                    iB5 = 0;
                }
                f7 = 2.0f * fT;
                int iB115 = kotlin.math.c.b(f7);
                if (z12) {
                    f8 = 12.0f;
                    iB6 = kotlin.math.c.b(12.0f * fT);
                } else {
                    f8 = 12.0f;
                    iB6 = 0;
                }
                if (z5) {
                    iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
                } else {
                    iC7 = 0;
                }
                if (z7) {
                    iB7 = kotlin.math.c.b(f7);
                } else {
                    iB7 = 0;
                }
                return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB115, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB113 + iB114, iC2), i7) + iB7;
            }
            z5 = z13;
            if (wVar == 0) {
                f5 = 6.0f;
                if (!z6) {
                    if (!z6) {
                        str = wVar.b;
                        if (str != null) {
                            f6 = 12.0f;
                            iC4 = 0;
                        } else {
                            f6 = 12.0f;
                            iC4 = 0;
                        }
                        if (iD2 == 1) {
                            iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                        } else if (iD2 != 2) {
                            iC5 = 0;
                        } else {
                            iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                        }
                        iB3 = iC4 + iC5;
                    }
                } else if (!z6) {
                    str = wVar.b;
                    if (str != null) {
                        f6 = 12.0f;
                        iC4 = 0;
                    } else {
                        f6 = 12.0f;
                        iC4 = 0;
                    }
                    if (iD2 == 1) {
                        iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                    } else if (iD2 != 2) {
                        iC5 = 0;
                    } else {
                        iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                    }
                    iB3 = iC4 + iC5;
                }
                if (wVar != null) {
                    iB4 = 0;
                } else {
                    iB4 = 0;
                }
                if (!zIsEmpty) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                int iB116 = kotlin.math.c.b(i2 * 1.1743f);
                int iB117 = kotlin.math.c.b(f5 * fT);
                if (z2) {
                    iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                } else {
                    iC6 = 0;
                }
                if (z3) {
                    iB5 = kotlin.math.c.b(23.0f * fT);
                } else {
                    iB5 = 0;
                }
                f7 = 2.0f * fT;
                int iB118 = kotlin.math.c.b(f7);
                if (z12) {
                    f8 = 12.0f;
                    iB6 = kotlin.math.c.b(12.0f * fT);
                } else {
                    f8 = 12.0f;
                    iB6 = 0;
                }
                if (z5) {
                    iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
                } else {
                    iC7 = 0;
                }
                if (z7) {
                    iB7 = kotlin.math.c.b(f7);
                } else {
                    iB7 = 0;
                }
                return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB118, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB116 + iB117, iC2), i7) + iB7;
            }
            f5 = 6.0f;
            iB3 = 0;
            if (wVar != null) {
                iB4 = 0;
            } else {
                iB4 = 0;
            }
            if (!zIsEmpty) {
                z7 = true;
            } else {
                z7 = true;
            }
            int iB119 = kotlin.math.c.b(i2 * 1.1743f);
            int iB1110 = kotlin.math.c.b(f5 * fT);
            if (z2) {
                iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
            } else {
                iC6 = 0;
            }
            if (z3) {
                iB5 = kotlin.math.c.b(23.0f * fT);
            } else {
                iB5 = 0;
            }
            f7 = 2.0f * fT;
            int iB1111 = kotlin.math.c.b(f7);
            if (z12) {
                f8 = 12.0f;
                iB6 = kotlin.math.c.b(12.0f * fT);
            } else {
                f8 = 12.0f;
                iB6 = 0;
            }
            if (z5) {
                iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
            } else {
                iC7 = 0;
            }
            if (z7) {
                iB7 = kotlin.math.c.b(f7);
            } else {
                iB7 = 0;
            }
            return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB1111, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB119 + iB1110, iC2), i7) + iB7;
        }
        i5 = i4;
        vVar = vVar;
        iB = kotlin.math.c.b(43.0f * fT);
        if (str7 != null) {
            f3 = 12.0f;
            f4 = 11.0f;
            iC = 0;
        } else {
            f3 = 12.0f;
            f4 = 11.0f;
            iC = 0;
        }
        if (zIsEmpty) {
            iC2 = androidx.camera.core.c.C(fT, f4, f3, z);
        } else {
            iC2 = androidx.camera.core.c.C(fT, f4, f3, z);
        }
        i6 = i3;
        if (i6 == 1) {
            iC3 = androidx.camera.core.c.C(fT, 17.0f, 18.0f, z);
        } else if (i6 == 2) {
            iC3 = androidx.camera.core.c.C(fT, 33.0f, 35.0f, z);
        } else if (i6 != 3) {
            iC3 = 0;
        } else {
            iC3 = androidx.camera.core.c.C(fT, 49.0f, 52.0f, z);
        }
        if (i5 <= 0) {
            z11 = z11;
            i7 = 0;
        } else {
            if (z15) {
                iB2 = (kotlin.math.c.b(19.0f * fT) * i5) + kotlin.math.c.b(4.0f * fT);
            } else {
                iB2 = (kotlin.math.c.b(9.0f * fT) + androidx.camera.core.c.C(fT, 12.0f, 13.0f, z)) * i5;
            }
            i7 = iB2;
        }
        if (wVar != 0) {
            z5 = z13;
            if (wVar.f72705e) {
            }
            if (wVar == 0) {
                f5 = 6.0f;
                if (!z6) {
                    if (!z6) {
                        str = wVar.b;
                        if (str != null) {
                            f6 = 12.0f;
                            iC4 = 0;
                        } else {
                            f6 = 12.0f;
                            iC4 = 0;
                        }
                        if (iD2 == 1) {
                            iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                        } else if (iD2 != 2) {
                            iC5 = 0;
                        } else {
                            iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                        }
                        iB3 = iC4 + iC5;
                    }
                } else if (!z6) {
                    str = wVar.b;
                    if (str != null) {
                        f6 = 12.0f;
                        iC4 = 0;
                    } else {
                        f6 = 12.0f;
                        iC4 = 0;
                    }
                    if (iD2 == 1) {
                        iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                    } else if (iD2 != 2) {
                        iC5 = 0;
                    } else {
                        iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                    }
                    iB3 = iC4 + iC5;
                }
                if (wVar != null) {
                    iB4 = 0;
                } else {
                    iB4 = 0;
                }
                if (!zIsEmpty) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                int iB1112 = kotlin.math.c.b(i2 * 1.1743f);
                int iB1113 = kotlin.math.c.b(f5 * fT);
                if (z2) {
                    iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
                } else {
                    iC6 = 0;
                }
                if (z3) {
                    iB5 = kotlin.math.c.b(23.0f * fT);
                } else {
                    iB5 = 0;
                }
                f7 = 2.0f * fT;
                int iB1114 = kotlin.math.c.b(f7);
                if (z12) {
                    f8 = 12.0f;
                    iB6 = kotlin.math.c.b(12.0f * fT);
                } else {
                    f8 = 12.0f;
                    iB6 = 0;
                }
                if (z5) {
                    iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
                } else {
                    iC7 = 0;
                }
                if (z7) {
                    iB7 = kotlin.math.c.b(f7);
                } else {
                    iB7 = 0;
                }
                return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB1114, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB1112 + iB1113, iC2), i7) + iB7;
            }
            f5 = 6.0f;
            iB3 = 0;
            if (wVar != null) {
                iB4 = 0;
            } else {
                iB4 = 0;
            }
            if (!zIsEmpty) {
                z7 = true;
            } else {
                z7 = true;
            }
            int iB1115 = kotlin.math.c.b(i2 * 1.1743f);
            int iB1116 = kotlin.math.c.b(f5 * fT);
            if (z2) {
                iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
            } else {
                iC6 = 0;
            }
            if (z3) {
                iB5 = kotlin.math.c.b(23.0f * fT);
            } else {
                iB5 = 0;
            }
            f7 = 2.0f * fT;
            int iB1117 = kotlin.math.c.b(f7);
            if (z12) {
                f8 = 12.0f;
                iB6 = kotlin.math.c.b(12.0f * fT);
            } else {
                f8 = 12.0f;
                iB6 = 0;
            }
            if (z5) {
                iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
            } else {
                iC7 = 0;
            }
            if (z7) {
                iB7 = kotlin.math.c.b(f7);
            } else {
                iB7 = 0;
            }
            return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB1117, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB1115 + iB1116, iC2), i7) + iB7;
        }
        z5 = z13;
        if (wVar == 0) {
            f5 = 6.0f;
            if (!z6) {
                if (!z6) {
                    str = wVar.b;
                    if (str != null) {
                        f6 = 12.0f;
                        iC4 = 0;
                    } else {
                        f6 = 12.0f;
                        iC4 = 0;
                    }
                    if (iD2 == 1) {
                        iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                    } else if (iD2 != 2) {
                        iC5 = 0;
                    } else {
                        iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                    }
                    iB3 = iC4 + iC5;
                }
            } else if (!z6) {
                str = wVar.b;
                if (str != null) {
                    f6 = 12.0f;
                    iC4 = 0;
                } else {
                    f6 = 12.0f;
                    iC4 = 0;
                }
                if (iD2 == 1) {
                    iC5 = androidx.camera.core.c.C(fT, f6, 13.0f, z);
                } else if (iD2 != 2) {
                    iC5 = 0;
                } else {
                    iC5 = androidx.camera.core.c.C(fT, 24.0f, 25.0f, z);
                }
                iB3 = iC4 + iC5;
            }
            if (wVar != null) {
                iB4 = 0;
            } else {
                iB4 = 0;
            }
            if (!zIsEmpty) {
                z7 = true;
            } else {
                z7 = true;
            }
            int iB1118 = kotlin.math.c.b(i2 * 1.1743f);
            int iB1119 = kotlin.math.c.b(f5 * fT);
            if (z2) {
                iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
            } else {
                iC6 = 0;
            }
            if (z3) {
                iB5 = kotlin.math.c.b(23.0f * fT);
            } else {
                iB5 = 0;
            }
            f7 = 2.0f * fT;
            int iB11110 = kotlin.math.c.b(f7);
            if (z12) {
                f8 = 12.0f;
                iB6 = kotlin.math.c.b(12.0f * fT);
            } else {
                f8 = 12.0f;
                iB6 = 0;
            }
            if (z5) {
                iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
            } else {
                iC7 = 0;
            }
            if (z7) {
                iB7 = kotlin.math.c.b(f7);
            } else {
                iB7 = 0;
            }
            return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB11110, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB1118 + iB1119, iC2), i7) + iB7;
        }
        f5 = 6.0f;
        iB3 = 0;
        if (wVar != null) {
            iB4 = 0;
        } else {
            iB4 = 0;
        }
        if (!zIsEmpty) {
            z7 = true;
        } else {
            z7 = true;
        }
        int iB11111 = kotlin.math.c.b(i2 * 1.1743f);
        int iB11112 = kotlin.math.c.b(f5 * fT);
        if (z2) {
            iC6 = androidx.camera.core.c.C(fT, 12.0f, 13.0f, z);
        } else {
            iC6 = 0;
        }
        if (z3) {
            iB5 = kotlin.math.c.b(23.0f * fT);
        } else {
            iB5 = 0;
        }
        f7 = 2.0f * fT;
        int iB11113 = kotlin.math.c.b(f7);
        if (z12) {
            f8 = 12.0f;
            iB6 = kotlin.math.c.b(12.0f * fT);
        } else {
            f8 = 12.0f;
            iB6 = 0;
        }
        if (z5) {
            iC7 = androidx.camera.core.c.C(fT, 11.0f, f8, z);
        } else {
            iC7 = 0;
        }
        if (z7) {
            iB7 = kotlin.math.c.b(f7);
        } else {
            iB7 = 0;
        }
        return iB3 + iB4 + Math.max(iB6, iC7) + androidx.activity.a.a(iC3, iB11113, androidx.activity.a.a(iB, iC, iC6 + iB5 + iB11111 + iB11112, iC2), i7) + iB7;
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        ViewPager viewPager = (ViewPager) this.f69688c;
        k2 k2VarJ = x0.j(view, k2Var);
        if (k2VarJ.f9964a.o()) {
            return k2VarJ;
        }
        Rect rect = (Rect) this.b;
        rect.left = k2VarJ.b();
        rect.top = k2VarJ.d();
        rect.right = k2VarJ.c();
        rect.bottom = k2VarJ.a();
        int childCount = viewPager.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            k2 k2VarD = x0.d(viewPager.getChildAt(i2), k2VarJ);
            rect.left = Math.min(k2VarD.b(), rect.left);
            rect.top = Math.min(k2VarD.d(), rect.top);
            rect.right = Math.min(k2VarD.c(), rect.right);
            rect.bottom = Math.min(k2VarD.a(), rect.bottom);
        }
        return k2VarJ.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void i() {
        this.b = null;
        this.f69688c = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.google.android.exoplayer2.mediacodec.c A(com.google.android.exoplayer2.mediacodec.i iVar) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        String str = iVar.f17936a.f17940a;
        com.google.android.exoplayer2.mediacodec.c cVar = null;
        try {
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.c.b(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                com.google.android.exoplayer2.mediacodec.c cVar2 = new com.google.android.exoplayer2.mediacodec.c(mediaCodecCreateByCodecName, (HandlerThread) ((com.google.android.exoplayer2.mediacodec.b) this.b).get(), (HandlerThread) ((com.google.android.exoplayer2.mediacodec.b) this.f69688c).get());
                try {
                    com.google.android.exoplayer2.util.c.m();
                    com.google.android.exoplayer2.mediacodec.c.b(cVar2, iVar.b, iVar.f17938d, iVar.f17939e);
                    return cVar2;
                } catch (Exception e2) {
                    e = e2;
                    cVar = cVar2;
                    if (cVar != null) {
                        cVar.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            mediaCodecCreateByCodecName = null;
        }
    }

    public synchronized Map l() {
        try {
            if (((Map) this.f69688c) == null) {
                this.f69688c = Collections.unmodifiableMap(new HashMap((HashMap) this.b));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.f69688c;
    }

    public void n(in.swiggy.android.tejas.payment.model.placeorder.e eVar, BaseException baseException) {
        in.swiggy.android.payment.utility.placeorder.f fVar = (in.swiggy.android.payment.utility.placeorder.f) this.f69688c;
        s sVar = (s) this.b;
        if (sVar != null) {
            sVar.b(baseException);
        }
        in.swiggy.android.payment.utility.placeorder.f.a(fVar, eVar != null ? eVar.getOrder() : null);
        fVar.f61817j.v(baseException != null ? baseException.errorCode : 0, baseException != null ? baseException.a() : null);
    }

    public void o() {
        FragmentManager supportFragmentManager;
        in.swiggy.android.payment.utility.placeorder.f fVar = (in.swiggy.android.payment.utility.placeorder.f) this.f69688c;
        int i2 = fVar.o;
        int i3 = fVar.f61819l;
        s sVar = (s) this.b;
        if (i2 < i3) {
            com.bumptech.glide.f.n(fVar.n, new in.swiggy.android.payment.utility.placeorder.e(0, fVar, sVar));
            return;
        }
        String string = fVar.f61813f.getString(in.swiggy.android.payment.f.payment_timeout_message);
        string.getClass();
        try {
            CustomDialog customDialogU = in.swiggy.android.commonapp.navigator.a.u(1, null, string, null, null, in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE, ((in.swiggy.android.dependencyconfig.d) fVar.f61818k).a(), BusinessLine.Food);
            customDialogU.y1(new in.swiggy.android.nux.loginsignup.ui.otp.a(10, sVar, fVar));
            AppCompatActivity appCompatActivity = (AppCompatActivity) fVar.f61812e.get();
            if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
                return;
            }
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogU, supportFragmentManager, "dialog", false);
        } catch (Exception e2) {
            FirebaseCrashlytics.getInstance().recordException(e2);
        }
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        ((u) this.f69688c).onError(th);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        in.swiggy.android.nux.fragments.b.v();
        o oVar = (o) this.b;
        androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) this.f69688c;
        if (oVar == ((o) kVar.f1365c)) {
            in.swiggy.android.instamart_widgets.di.b.h0("CaptureNode", "request aborted, id=" + ((o) kVar.f1365c).f1383a);
            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) kVar.f1368f;
            if (jVar != null) {
                jVar.f69783c = null;
            }
            kVar.f1365c = null;
        }
    }

    @Override // io.reactivex.u
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace((AtomicReference) this.b, bVar);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        switch (this.f69687a) {
            case 1:
                break;
            default:
                ((u) this.f69688c).onSuccess(obj);
                break;
        }
    }

    public int p(float f2) {
        return kotlin.math.c.b(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.b)).t() * f2);
    }

    public void q(int i2, int i3, int i4, int i5) {
        CardView cardView = (CardView) this.f69688c;
        cardView.f2039d.set(i2, i3, i4, i5);
        Rect rect = cardView.f2038c;
        super/*android.view.View*/.setPadding(i2 + rect.left, i3 + rect.top, i4 + rect.right, i5 + rect.bottom);
    }

    public int r(CharSequence charSequence, int i2, float f2, Font font, float f3) {
        if (charSequence.length() == 0) {
            return 0;
        }
        if (i2 <= 0) {
            return 1;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.b)).t() * f2);
        textPaint.setTypeface(((in.swiggy.android.commonsui.view.fonts.d) this.f69688c).a(font));
        textPaint.setLetterSpacing(f3);
        return new StaticLayout(charSequence, textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
    }

    public void s(View view, float[] fArr) {
        float[] fArr2 = (float[]) this.b;
        Object parent = view.getParent();
        if (parent instanceof View) {
            s((View) parent, fArr);
            float f2 = -view.getScrollX();
            float f3 = -view.getScrollY();
            Function1 function1 = h0.f8055a;
            n0.d(fArr2);
            n0.f(fArr2, f2, f3);
            h0.c(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            n0.d(fArr2);
            n0.f(fArr2, left, top);
            h0.c(fArr, fArr2);
        } else {
            int[] iArr = (int[]) this.f69688c;
            view.getLocationInWindow(iArr);
            float f4 = -view.getScrollX();
            float f5 = -view.getScrollY();
            Function1 function2 = h0.f8055a;
            n0.d(fArr2);
            n0.f(fArr2, f4, f5);
            h0.c(fArr, fArr2);
            float f6 = iArr[0];
            float f7 = iArr[1];
            n0.d(fArr2);
            n0.f(fArr2, f6, f7);
            h0.c(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        i0.n(matrix, fArr2);
        h0.c(fArr, fArr2);
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        j7 i7Var;
        int i2 = 1;
        g1 g1Var = (g1) this.b;
        g1 g1Var2 = (g1) this.f69688c;
        if (g1Var2 == null) {
            return g1Var;
        }
        g1 g1Var3 = new g1(g1Var2.b, null, null, null, null, null, null, null, false, 16382);
        k1 k1VarU = in.swiggy.android.widget.multisizemxn.item.n.u(g1Var.f26026c, g1Var2.f26026c, g1Var3.f26026c);
        j7 j7Var = g1Var.f26027d;
        j7 j7Var2 = g1Var2.f26027d;
        if ((j7Var instanceof i7) && (j7Var2 instanceof i7)) {
            new i7("", null, null, true);
            i7 i7Var2 = (i7) j7Var;
            i7 i7Var3 = (i7) j7Var2;
            String str = (String) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(i7Var2.b, i7Var3.b, "");
            Float f2 = (Float) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(i7Var2.f26187c, i7Var3.f26187c, null);
            Float f3 = (Float) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(i7Var2.f26188d, i7Var3.f26188d, null);
            boolean zBooleanValue = ((Boolean) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Boolean.valueOf(i7Var2.f26189e), Boolean.valueOf(i7Var3.f26189e), true)).booleanValue();
            str.getClass();
            i7Var = new i7(str, f2, f3, zBooleanValue);
        } else {
            i7Var = (j7) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(j7Var, j7Var2, g1Var3.f26027d);
        }
        return g1.c(g1Var, null, k1VarU, i7Var, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.A(g1Var.f26028e, g1Var2.f26028e, g1Var3.f26028e), ((m2) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new m2(g1Var.f26029f), new m2(g1Var2.f26029f), new m2(2))).f26221a, (y6) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(g1Var.f26030g, g1Var2.f26030g, g1Var3.f26030g), ((b7) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new b7(g1Var.f26031h), new b7(g1Var2.f26031h), new b7(i2))).f26138a, (m7) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(g1Var.f26032i, g1Var2.f26032i, g1Var3.f26032i), (m7) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(g1Var.f26033j, g1Var2.f26033j, g1Var3.f26033j), (m7) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(g1Var.f26034k, g1Var2.f26034k, g1Var3.f26034k), ((Boolean) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Boolean.valueOf(g1Var.f26035l), Boolean.valueOf(g1Var2.f26035l), Boolean.valueOf(g1Var3.f26035l))).booleanValue(), ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(g1Var.f26036m), Float.valueOf(g1Var2.f26036m), Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))).floatValue(), ((Boolean) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Boolean.valueOf(g1Var.n), Boolean.valueOf(g1Var2.n), true)).booleanValue(), (b5) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(g1Var.o, g1Var2.o, null), 1);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.f69687a = i2;
        this.b = obj;
        this.f69688c = obj2;
    }

    public j(IFeatureFlags iFeatureFlags) {
        this.f69687a = 21;
        iFeatureFlags.getClass();
        this.b = iFeatureFlags;
        this.f69688c = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 12));
    }

    public j(SharedPreferences sharedPreferences) {
        this.f69687a = 17;
        sharedPreferences.getClass();
        this.b = sharedPreferences;
        this.f69688c = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 29));
    }

    public j(in.swiggy.android.repositories.interfaces.a aVar) {
        this.f69687a = 16;
        aVar.getClass();
        this.b = aVar;
        this.f69688c = new in.swiggy.android.dosplitbill.presentation.ui.b(4);
    }

    public j(g1 g1Var, g1 g1Var2) {
        this.f69687a = 12;
        g1Var.getClass();
        this.b = g1Var;
        this.f69688c = g1Var2;
    }

    public j(IFeatureFlags iFeatureFlags, SearchEntryPoint searchEntryPoint) {
        this.f69687a = 13;
        searchEntryPoint.getClass();
        this.b = iFeatureFlags;
        this.f69688c = searchEntryPoint;
    }

    public j(ViewTypeConfig viewTypeConfig, Resources resources) {
        this.f69687a = 23;
        viewTypeConfig.getClass();
        resources.getClass();
        this.b = viewTypeConfig;
        this.f69688c = resources;
    }

    public j(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar) {
        this.f69687a = 19;
        iFeatureFlags.getClass();
        aVar.getClass();
        this.b = iFeatureFlags;
        this.f69688c = aVar;
    }

    public j(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.view.fonts.d dVar) {
        this.f69687a = 20;
        cVar.getClass();
        dVar.getClass();
        this.b = cVar;
        this.f69688c = dVar;
    }

    public j(Context context, t tVar, t tVar2, com.moengage.core.internal.storage.database.g gVar, com.moengage.core.internal.storage.database.g gVar2) {
        this.f69687a = 11;
        context.getClass();
        this.b = new com.moengage.core.internal.repository.local.j(context, tVar, 0);
        this.f69688c = new com.moengage.core.internal.repository.local.j(context, tVar2, 0);
    }

    public j(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        this.f69687a = 0;
        cVar.getClass();
        kVar.getClass();
        this.b = cVar;
        this.f69688c = kVar;
    }

    public /* synthetic */ j(char c2, int i2) {
        this.f69687a = i2;
    }

    public j(int i2) {
        this.f69687a = 7;
        com.google.android.exoplayer2.mediacodec.b bVar = new com.google.android.exoplayer2.mediacodec.b(i2, 0);
        com.google.android.exoplayer2.mediacodec.b bVar2 = new com.google.android.exoplayer2.mediacodec.b(i2, 1);
        this.b = bVar;
        this.f69688c = bVar2;
    }

    public j(androidx.camera.core.imagecapture.k kVar, o oVar) {
        this.f69687a = 1;
        this.f69688c = kVar;
        this.b = oVar;
    }

    public j(ViewPager viewPager) {
        this.f69687a = 4;
        this.f69688c = viewPager;
        this.b = new Rect();
    }

    public j(CardView cardView) {
        this.f69687a = 2;
        this.f69688c = cardView;
    }

    public j(float[] fArr) {
        this.f69687a = 3;
        this.b = fArr;
        this.f69688c = new int[2];
    }
}
