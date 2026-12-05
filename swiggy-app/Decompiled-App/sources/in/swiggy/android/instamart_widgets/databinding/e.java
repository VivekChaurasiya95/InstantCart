package in.swiggy.android.instamart_widgets.databinding;

import android.graphics.Color;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final AppCompatTextView A;
    public in.swiggy.android.instamart_widgets.featuredproducts.l B;
    public final ConstraintLayout C;
    public final h D;
    public long E;
    public final DlsTextView w;
    public final SwiggyCommonRecyclerView x;
    public final DlsTextView y;
    public final LinearLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        F = zVar;
        zVar.Q(0, new String[]{"include_featured_products_rail"}, new int[]{6}, new int[]{in.swiggy.android.instamart_widgets.f.include_featured_products_rail});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.promo_banner_wrapper, 7);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.promo_banner_container, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, F, G);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = swiggyCommonRecyclerView;
        this.y = dlsTextView2;
        this.z = linearLayout;
        this.A = appCompatTextView;
        this.E = -1L;
        dlsTextView.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        h hVar = (h) objArrX[6];
        this.D = hVar;
        if (hVar != null) {
            hVar.f10148k = this;
        }
        dlsTextView2.setTag(null);
        linearLayout.setTag(null);
        appCompatTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.instamart_widgets.featuredproducts.l) obj;
        synchronized (this) {
            this.E |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:106:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:123:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:126:0x0206 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0208  */
    /* JADX WARN: Code duplicated, block: B:129:0x020d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0216 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0218  */
    /* JADX WARN: Code duplicated, block: B:135:0x021d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0224  */
    /* JADX WARN: Code duplicated, block: B:139:0x0226  */
    /* JADX WARN: Code duplicated, block: B:141:0x0229  */
    /* JADX WARN: Code duplicated, block: B:142:0x022b  */
    /* JADX WARN: Code duplicated, block: B:144:0x022e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0230  */
    /* JADX WARN: Code duplicated, block: B:148:0x023b  */
    /* JADX WARN: Code duplicated, block: B:152:0x029a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0384  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01be  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.view.View, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r44v0, types: [androidx.databinding.z, in.swiggy.android.instamart_widgets.databinding.e] */
    /* JADX WARN: Type inference failed for: r4v14, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.graphics.drawable.Drawable] */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        Throwable th;
        long j4;
        long j5;
        long j6;
        String strD;
        String strE;
        String strA;
        ArrayList arrayList;
        String strE2;
        in.swiggy.android.tejas.commons.gradient.b bVarA;
        in.swiggy.android.tejas.commons.gradient.b bVarD;
        HashMap map;
        int i2;
        boolean z;
        int iIntValue;
        boolean z2;
        int color;
        int i3;
        int color2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j7;
        long j8;
        int i4;
        int i5;
        int i6;
        in.swiggy.android.tejas.commons.gradient.b bVar;
        ?? r2;
        float[] fArrCopyOf;
        long j9;
        long j10;
        long j11;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        boolean zIsEmpty3;
        boolean z7;
        HashMap map2;
        ArrayList arrayListB;
        int color3;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.instamart_widgets.featuredproducts.l lVar = this.B;
        if ((j2 & 7) != 0) {
            ObservableInt observableInt = lVar != null ? lVar.G : null;
            R(0, observableInt);
            i3 = observableInt != null ? observableInt.b : 0;
            long j12 = j2 & 6;
            j3 = 7;
            if (j12 != 0) {
                if (lVar != null) {
                    strD = lVar.f54558a.d();
                    try {
                        String strE3 = lVar.f54558a.c().e();
                        if (strE3 == null) {
                            strE3 = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
                        } else {
                            if (StringsKt.T(strE3)) {
                                strE3 = null;
                            }
                            if (strE3 == null) {
                                strE3 = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
                            }
                        }
                        color = Color.parseColor(strE3);
                    } catch (Exception unused) {
                        color = -1;
                    }
                    j4 = 256;
                    strE = lVar.f54558a.e();
                    strA = lVar.f54558a.a().a();
                    j5 = 16;
                    map2 = (HashMap) lVar.S.getF87262a();
                    in.swiggy.android.tejas.im.featuredproducts.d dVar = lVar.f54558a;
                    if (dVar.d().length() <= 0 || dVar.e().length() <= 0) {
                        j6 = 16384;
                        strE2 = dVar.e();
                    } else {
                        j6 = 16384;
                        strE2 = defpackage.w.m(dVar.d(), " ", dVar.e());
                    }
                    bVarA = lVar.f54558a.c().a();
                    bVarD = lVar.f54558a.c().d();
                    arrayListB = lVar.b();
                    z7 = true;
                    try {
                        String strC = lVar.f54558a.c().c();
                        if (strC == null) {
                            strC = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
                        } else {
                            if (StringsKt.T(strC)) {
                                strC = null;
                            }
                            if (strC == null) {
                                strC = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
                            }
                        }
                        color2 = Color.parseColor(strC);
                    } catch (Exception unused2) {
                        color2 = -1;
                    }
                    th = null;
                    iIntValue = ((Number) lVar.D.getF87262a()).intValue();
                    color3 = in.swiggy.android.instamart_widgets.featuredproducts.l.U;
                    try {
                        String strB = lVar.f54558a.a().b();
                        if (strB != null) {
                            if (StringsKt.T(strB)) {
                                strB = null;
                            }
                            if (strB != null) {
                                color3 = Color.parseColor(strB);
                            }
                        }
                    } catch (Exception unused3) {
                    }
                } else {
                    th = null;
                    j4 = 256;
                    j5 = 16;
                    j6 = 16384;
                    z7 = true;
                    strD = null;
                    strE = null;
                    strA = null;
                    map2 = null;
                    strE2 = null;
                    bVarA = null;
                    bVarD = null;
                    arrayListB = null;
                    iIntValue = 0;
                    color = 0;
                    color2 = 0;
                    color3 = 0;
                }
                z2 = strD != null ? z7 : false;
                z3 = strE != null ? z7 : false;
                boolean z8 = strE2 != null ? z7 : false;
                if (j12 != 0) {
                    j2 = z2 ? j2 | j6 : j2 | 8192;
                }
                if ((j2 & 6) != 0) {
                    j2 = z3 ? j2 | j5 : j2 | 8;
                }
                if ((j2 & 6) != 0) {
                    j2 = z8 ? j2 | j4 : j2 | 128;
                }
                j2 = j2;
                i2 = color3;
                z = z8;
                map = map2;
                arrayList = arrayListB;
            } else {
                th = null;
                j4 = 256;
                j5 = 16;
                j6 = 16384;
                strD = null;
                strE = null;
                strA = null;
                arrayList = null;
                strE2 = null;
                bVarA = null;
                bVarD = null;
                map = null;
                i2 = 0;
                z = false;
                iIntValue = 0;
                z2 = false;
                color = 0;
            }
            if ((j2 & j4) != 0) {
                if (strE2 != null) {
                    zIsEmpty3 = strE2.isEmpty();
                } else {
                    zIsEmpty3 = false;
                }
                z4 = !zIsEmpty3;
            } else {
                z4 = false;
            }
            if ((j2 & j5) != 0) {
                if (strE != null) {
                    zIsEmpty2 = strE.isEmpty();
                } else {
                    zIsEmpty2 = false;
                }
                z5 = !zIsEmpty2;
            } else {
                z5 = false;
            }
            if ((j2 & j6) != 0) {
                if (strD != null) {
                    zIsEmpty = strD.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z6 = !zIsEmpty;
            } else {
                z6 = false;
            }
            j7 = j2 & 6;
            if (j7 != 0) {
                if (!z3) {
                    z5 = false;
                }
                if (!z) {
                    z4 = false;
                }
                if (!z2) {
                    z6 = false;
                }
                if (j7 != 0) {
                    if (z5) {
                        j11 = 4096;
                    } else {
                        j11 = 2048;
                    }
                    j8 = j2 | j11;
                } else {
                    j8 = j2;
                }
                if ((j8 & 6) != 0) {
                    if (z4) {
                        j10 = FileUtils.ONE_KB;
                    } else {
                        j10 = 512;
                    }
                    j8 |= j10;
                }
                if ((j8 & 6) != 0) {
                    if (z6) {
                        j9 = 64;
                    } else {
                        j9 = 32;
                    }
                    j8 |= j9;
                }
                i4 = 8;
                if (z5) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                if (z4) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                if (z6) {
                    i4 = 0;
                }
            } else {
                j8 = j2;
                i4 = 0;
                i5 = 0;
                i6 = 0;
            }
            if ((j8 & 6) != 0) {
                bVar = bVarD;
                com.bumptech.glide.d.y0(this.w, strA);
                this.w.setTextColor(i2);
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, arrayList);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
                kotlin.jvm.internal.m.e0(this.C, iIntValue);
                in.swiggy.android.instamart_widgets.di.a.L(this.C, bVarA);
                this.D.Z(lVar);
                com.bumptech.glide.d.y0(this.y, strE);
                kotlin.jvm.internal.m.d(this.y, i5);
                this.y.setTextColor(color);
                kotlin.jvm.internal.m.d(this.z, i6);
                r2 = this.z;
                r2.getClass();
                if (bVar != null || bVar.a().isEmpty()) {
                    r2.setBackground(th);
                } else {
                    try {
                        List listA = bVar.a();
                        ArrayList arrayList2 = new ArrayList(b0.q(listA, 10));
                        int i7 = 0;
                        for (Object obj : listA) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                a0.p();
                                throw th;
                            }
                            int iQ = com.facebook.appevents.internal.e.Q((String) obj, 0);
                            Float f2 = (Float) CollectionsKt.W(i7, bVar.c());
                            if (f2 != null) {
                                float fFloatValue = f2.floatValue();
                                if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO <= fFloatValue && fFloatValue <= 1.0f) {
                                    iQ = androidx.core.graphics.b.e(iQ, (int) (f2.floatValue() * 255.0f));
                                }
                            }
                            arrayList2.add(Integer.valueOf(iQ));
                            i7 = i8;
                        }
                        int[] iArrD0 = CollectionsKt.D0(arrayList2);
                        if (iArrD0.length < 2) {
                            r2.setBackground(th);
                        } else {
                            int length = iArrD0.length;
                            if (length < 2) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            float[] fArr = in.swiggy.android.instamart_widgets_kit.bindingadapters.n.f55016a;
                            if (length == 3) {
                                fArrCopyOf = Arrays.copyOf(fArr, 3);
                            } else {
                                Float fL = x.L(fArr);
                                fL.getClass();
                                float fFloatValue2 = fL.floatValue();
                                Float fJ = x.J(fArr);
                                fJ.getClass();
                                float fFloatValue3 = fJ.floatValue();
                                float[] fArr2 = new float[length];
                                for (int i9 = 0; i9 < length; i9++) {
                                    fArr2[i9] = (((fFloatValue3 - fFloatValue2) * i9) / (length - 1)) + fFloatValue2;
                                }
                                fArrCopyOf = fArr2;
                            }
                            r2.setBackground(new in.swiggy.android.instamart_widgets_kit.bindingadapters.h(iArrD0, fArrCopyOf, r2.getResources().getDisplayMetrics().density * 6.0f));
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        r2.setBackground(null);
                    }
                }
                com.bumptech.glide.d.y0(this.A, strD);
                kotlin.jvm.internal.m.d(this.A, i4);
                this.A.setTextColor(color2);
            }
            if ((j8 & j3) != 0) {
                this.C.setMinHeight(i3);
            }
            this.D.h();
        }
        j3 = 7;
        th = null;
        j4 = 256;
        j5 = 16;
        j6 = 16384;
        strD = null;
        strE = null;
        strA = null;
        arrayList = null;
        strE2 = null;
        bVarA = null;
        bVarD = null;
        map = null;
        i2 = 0;
        z = false;
        iIntValue = 0;
        z2 = false;
        color = 0;
        i3 = 0;
        color2 = 0;
        z3 = false;
        if ((j2 & j4) != 0) {
            if (strE2 != null) {
                zIsEmpty3 = strE2.isEmpty();
            } else {
                zIsEmpty3 = false;
            }
            z4 = !zIsEmpty3;
        } else {
            z4 = false;
        }
        if ((j2 & j5) != 0) {
            if (strE != null) {
                zIsEmpty2 = strE.isEmpty();
            } else {
                zIsEmpty2 = false;
            }
            z5 = !zIsEmpty2;
        } else {
            z5 = false;
        }
        if ((j2 & j6) != 0) {
            if (strD != null) {
                zIsEmpty = strD.isEmpty();
            } else {
                zIsEmpty = false;
            }
            z6 = !zIsEmpty;
        } else {
            z6 = false;
        }
        j7 = j2 & 6;
        if (j7 != 0) {
            if (!z3) {
                z5 = false;
            }
            if (!z) {
                z4 = false;
            }
            if (!z2) {
                z6 = false;
            }
            if (j7 != 0) {
                if (z5) {
                    j11 = 4096;
                } else {
                    j11 = 2048;
                }
                j8 = j2 | j11;
            } else {
                j8 = j2;
            }
            if ((j8 & 6) != 0) {
                if (z4) {
                    j10 = FileUtils.ONE_KB;
                } else {
                    j10 = 512;
                }
                j8 |= j10;
            }
            if ((j8 & 6) != 0) {
                if (z6) {
                    j9 = 64;
                } else {
                    j9 = 32;
                }
                j8 |= j9;
            }
            i4 = 8;
            if (z5) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            if (z4) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            if (z6) {
                i4 = 0;
            }
        } else {
            j8 = j2;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if ((j8 & 6) != 0) {
            bVar = bVarD;
            com.bumptech.glide.d.y0(this.w, strA);
            this.w.setTextColor(i2);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, arrayList);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
            kotlin.jvm.internal.m.e0(this.C, iIntValue);
            in.swiggy.android.instamart_widgets.di.a.L(this.C, bVarA);
            this.D.Z(lVar);
            com.bumptech.glide.d.y0(this.y, strE);
            kotlin.jvm.internal.m.d(this.y, i5);
            this.y.setTextColor(color);
            kotlin.jvm.internal.m.d(this.z, i6);
            r2 = this.z;
            r2.getClass();
            if (bVar != null) {
                r2.setBackground(th);
            } else {
                r2.setBackground(th);
            }
            com.bumptech.glide.d.y0(this.A, strD);
            kotlin.jvm.internal.m.d(this.A, i4);
            this.A.setTextColor(color2);
        }
        if ((j8 & j3) != 0) {
            this.C.setMinHeight(i3);
        }
        this.D.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 4L;
        }
        this.D.t();
        C();
    }
}
