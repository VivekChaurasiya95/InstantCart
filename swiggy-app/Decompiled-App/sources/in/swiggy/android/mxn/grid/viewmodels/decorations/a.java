package in.swiggy.android.mxn.grid.viewmodels.decorations;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.s1;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mxn.grid.basevm.d;
import in.swiggy.android.mxn.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f59556a;
    public final Rect b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f59557c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f59558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59559e;

    public a(d dVar) {
        this.f59556a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        int i2;
        in.swiggy.android.widget.commons.grid.a aVar;
        int i3;
        int i4;
        int i5;
        int i6;
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        int iP = ((e1) layoutParams).f11439a.p();
        d dVar = this.f59556a;
        int i7 = dVar.m2;
        boolean z = dVar.F2;
        int i8 = dVar.l2;
        boolean z2 = dVar.G2;
        int size = iP % dVar.I.size();
        int i9 = dVar.p2;
        if (size < i9) {
            i2 = dVar.n2;
        } else {
            i2 = i8 / ((z || ((aVar = dVar.I2) != null && aVar.d())) ? 1 : 2);
        }
        rect.left = i2;
        int i10 = 0;
        if (z) {
            i3 = 0;
        } else if (size < (dVar.q2 - 1) * i9 || z2) {
            in.swiggy.android.widget.commons.grid.a aVar2 = dVar.I2;
            if (aVar2 == null || !aVar2.d()) {
                i3 = i8 / 2;
            } else {
                i3 = 0;
            }
        } else {
            i3 = dVar.o2;
        }
        rect.right = i3;
        int i11 = z2 ? iP : size;
        try {
            if (i9 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            try {
                if (i9 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                i6 = i11 % i9;
                i4 = (i6 * i7) / i9;
                rect.top = i4;
                if (!z2) {
                    iP = size;
                }
                try {
                    if (i9 <= 0) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    int i12 = i9 - 1;
                    try {
                        if (i9 <= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        i5 = iP % i9;
                        i10 = ((i12 - i5) * i7) / i9;
                        rect.bottom = i10;
                    } catch (Exception unused) {
                        i5 = 0;
                    }
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                i6 = 0;
            }
        } catch (Exception unused4) {
            i4 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0195  */
    /* JADX WARN: Code duplicated, block: B:102:0x019c  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01cc A[Catch: Exception -> 0x01d2, TryCatch #5 {Exception -> 0x01d2, blocks: (B:116:0x01c9, B:117:0x01cc, B:118:0x01d1), top: B:220:0x01c9 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:133:0x0204  */
    /* JADX WARN: Code duplicated, block: B:135:0x0219  */
    /* JADX WARN: Code duplicated, block: B:137:0x0220  */
    /* JADX WARN: Code duplicated, block: B:143:0x022d  */
    /* JADX WARN: Code duplicated, block: B:145:0x023a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0241  */
    /* JADX WARN: Code duplicated, block: B:152:0x024d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0257  */
    /* JADX WARN: Code duplicated, block: B:156:0x0264  */
    /* JADX WARN: Code duplicated, block: B:158:0x026b  */
    /* JADX WARN: Code duplicated, block: B:165:0x027b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0283  */
    /* JADX WARN: Code duplicated, block: B:169:0x0285  */
    /* JADX WARN: Code duplicated, block: B:172:0x028a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0290  */
    /* JADX WARN: Code duplicated, block: B:176:0x029c  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:179:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:182:0x02af  */
    /* JADX WARN: Code duplicated, block: B:184:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:186:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:188:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:190:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:192:0x02de  */
    /* JADX WARN: Code duplicated, block: B:210:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x01dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x02fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x02f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x02e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0111  */
    /* JADX WARN: Code duplicated, block: B:65:0x0116  */
    /* JADX WARN: Code duplicated, block: B:68:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135 A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:72:0x0132, B:73:0x0135, B:74:0x013a), top: B:210:0x0132 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x013e  */
    /* JADX WARN: Code duplicated, block: B:83:0x015d  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0166  */
    /* JADX WARN: Code duplicated, block: B:89:0x016d  */
    /* JADX WARN: Code duplicated, block: B:96:0x017d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0188  */
    @Override // androidx.recyclerview.widget.b1
    public final void d(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        int i2;
        float f2;
        int iB;
        int i3;
        boolean z;
        int iF;
        int iG;
        int i4;
        int i5;
        int i6;
        float f3;
        int iB2;
        int i7;
        boolean z2;
        int i8;
        Drawable drawable;
        int intrinsicWidth;
        Drawable drawable2;
        int i9;
        int i10;
        Drawable drawable3;
        Drawable drawable4;
        int i11;
        Drawable drawable5;
        int intrinsicWidth2;
        Drawable drawable6;
        Drawable drawable7;
        float f4;
        float f5;
        Drawable drawable8;
        int intrinsicHeight;
        float f6;
        int i12;
        int iB3;
        Drawable drawable9;
        Drawable drawable10;
        float f7;
        float f8;
        float f9;
        int i13;
        Drawable drawable11;
        Drawable drawable12;
        int iA;
        Drawable drawable13;
        Drawable drawable14;
        float f10;
        float f11;
        Drawable drawable15;
        int intrinsicHeight2;
        float f12;
        int i14;
        Drawable drawable16;
        Drawable drawable17;
        Drawable drawable18;
        View childAt;
        Rect rect;
        int i15;
        Integer numValueOf;
        int iIntValue;
        boolean z3;
        int iF2;
        int iG2;
        int i16;
        int i17;
        float f13;
        int iMin;
        int i18;
        Drawable drawable19;
        Drawable drawable20;
        int iA2;
        Drawable drawable21;
        Drawable drawable22;
        canvas.getClass();
        s1Var.getClass();
        d dVar = this.f59556a;
        b bVar = dVar.V2;
        if (bVar.f59566h) {
            if (this.f59558d == null) {
                Drawable drawable23 = recyclerView.getResources().getDrawable(j.grid_divider);
                drawable23.getClass();
                this.f59558d = drawable23;
            }
            if (this.f59559e == 0) {
                this.f59559e = recyclerView.getContext().getResources().getDimensionPixelSize(g.dimen_0dp);
            }
            canvas.save();
            int i19 = 0;
            for (int childCount = recyclerView.getChildCount(); i19 < childCount; childCount = i3) {
                View childAt2 = recyclerView.getChildAt(i19);
                d1 layoutManager = recyclerView.getLayoutManager();
                Rect rect2 = this.b;
                if (layoutManager != null) {
                    RecyclerView.T(rect2, childAt2);
                }
                int iF3 = f(i19 < dVar.V2.f59564f);
                int iG3 = g(h(recyclerView, i19));
                int i20 = bVar.f59564f;
                int i21 = bVar.f59562d;
                if (i20 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                try {
                    i2 = i19 % i20;
                } catch (Exception unused) {
                    i2 = 0;
                }
                if (i20 <= 0) {
                    f2 = i2 / i20;
                } else {
                    try {
                        throw new IllegalArgumentException("Failed requirement.");
                    } catch (Exception unused2) {
                        f2 = 0.0f;
                    }
                }
                iB = rect2.top;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f14 = i21;
                    f10 = f2 * f14;
                    f11 = f14 / 2.0f;
                    drawable15 = this.f59558d;
                    if (drawable15 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicHeight2 = drawable15.getIntrinsicHeight();
                    if (f10 >= f11) {
                        i3 = childCount;
                        f12 = intrinsicHeight2;
                        if (f11 - f10 < f12 / 2.0f) {
                            i14 = rect2.top;
                            iB = c.b(f2 * f12) + i14;
                            drawable16 = this.f59558d;
                            if (drawable16 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable16.setBounds(iF3, i14, iG3, iB);
                            drawable17 = this.f59558d;
                            if (drawable17 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable17.draw(canvas);
                        }
                    } else if (f10 - f11 > intrinsicHeight2 / 2.0f) {
                        i3 = childCount;
                        iA2 = (c.a(((double) i21) * (((double) f2) - 0.5d)) + rect2.top) - (intrinsicHeight2 / 2);
                        iB = iA2 + intrinsicHeight2;
                        drawable21 = this.f59558d;
                        if (drawable21 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable21.setBounds(iF3, iA2, iG3, iB);
                        drawable22 = this.f59558d;
                        if (drawable22 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable22.draw(canvas);
                    } else {
                        i3 = childCount;
                        drawable18 = this.f59558d;
                        if (drawable18 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        int intrinsicHeight3 = drawable18.getIntrinsicHeight();
                        if (i19 > 0) {
                            childAt = recyclerView.getChildAt(i19 - 1);
                        } else {
                            childAt = null;
                        }
                        rect = this.f59557c;
                        if (childAt != null && recyclerView.getLayoutManager() != null) {
                            RecyclerView.T(rect, childAt);
                        }
                        i15 = rect.bottom;
                        numValueOf = Integer.valueOf(i15);
                        if (i15 == 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = Integer.MAX_VALUE;
                        }
                        if (i19 < dVar.V2.f59564f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        iF2 = f(z3);
                        iG2 = g(h(recyclerView, i19));
                        i16 = bVar.f59564f;
                        if (i16 > 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        try {
                            i17 = i19 % i16;
                        } catch (Exception unused3) {
                            i17 = 0;
                        }
                        if (i16 <= 0) {
                            f13 = i17 / i16;
                        } else {
                            try {
                                throw new IllegalArgumentException("Failed requirement.");
                            } catch (Exception unused4) {
                                f13 = 0.0f;
                            }
                        }
                        iMin = Math.min(rect2.top, iIntValue);
                        int iB4 = c.b(intrinsicHeight3 * f13) + iMin;
                        if (f13 == 0.5f) {
                            i18 = 1;
                        } else {
                            i18 = 0;
                        }
                        iB = iB4 - i18;
                        drawable19 = this.f59558d;
                        if (drawable19 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable19.setBounds(iF2, iMin, iG2, iB);
                        drawable20 = this.f59558d;
                        if (drawable20 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable20.draw(canvas);
                        i17 = 0;
                        if (i16 <= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        f13 = i17 / i16;
                        iMin = Math.min(rect2.top, iIntValue);
                        int iB5 = c.b(intrinsicHeight3 * f13) + iMin;
                        if (f13 == 0.5f) {
                            i18 = 1;
                        } else {
                            i18 = 0;
                        }
                        iB = iB5 - i18;
                        drawable19 = this.f59558d;
                        if (drawable19 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable19.setBounds(iF2, iMin, iG2, iB);
                        drawable20 = this.f59558d;
                        if (drawable20 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable20.draw(canvas);
                    }
                } else {
                    i3 = childCount;
                }
                if (i19 < dVar.V2.f59564f) {
                    z = true;
                } else {
                    z = false;
                }
                iF = f(z);
                iG = g(h(recyclerView, i19));
                i4 = bVar.f59564f;
                i5 = bVar.f59562d;
                if (i4 > 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                try {
                    i6 = i19 % i4;
                } catch (Exception unused5) {
                    i6 = 0;
                }
                if (i4 <= 0) {
                    f3 = ((i4 - 1) - i6) / i4;
                } else {
                    try {
                        throw new IllegalArgumentException("Failed requirement.");
                    } catch (Exception unused6) {
                        f3 = 0.0f;
                    }
                }
                iB2 = rect2.bottom;
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f15 = i5;
                    f4 = f15 / 2.0f;
                    f5 = f15 * f3;
                    drawable8 = this.f59558d;
                    if (drawable8 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicHeight = drawable8.getIntrinsicHeight();
                    if (f5 >= f4) {
                        f7 = f5 - f4;
                        f8 = intrinsicHeight;
                        f9 = f8 / 2.0f;
                        i13 = rect2.bottom;
                        if (f7 > f9) {
                            i7 = iB;
                            iA = (intrinsicHeight / 2) + (i13 - c.a((((double) f3) - 0.5d) * ((double) i5)));
                            iB3 = iA - intrinsicHeight;
                            drawable13 = this.f59558d;
                            if (drawable13 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable13.setBounds(iF, iB3, iG, iA);
                            drawable14 = this.f59558d;
                            if (drawable14 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable14.draw(canvas);
                            iB2 = iB3;
                        } else {
                            i7 = iB;
                            iB2 = i13 - c.b(f3 * f8);
                            drawable11 = this.f59558d;
                            if (drawable11 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable11.setBounds(iF, iB2, iG, i13);
                            drawable12 = this.f59558d;
                            if (drawable12 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable12.draw(canvas);
                        }
                    } else {
                        i7 = iB;
                        f6 = intrinsicHeight;
                        if (f4 - f5 < f6 / 2.0f) {
                            i12 = rect2.bottom;
                            iB3 = i12 - c.b(f3 * f6);
                            drawable9 = this.f59558d;
                            if (drawable9 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable9.setBounds(iF, iB3, iG, i12);
                            drawable10 = this.f59558d;
                            if (drawable10 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable10.draw(canvas);
                            iB2 = iB3;
                        }
                    }
                } else {
                    i7 = iB;
                }
                if (i19 < dVar.V2.f59564f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (bVar.f59565g > 0) {
                    i8 = rect2.right;
                    drawable = this.f59558d;
                    if (drawable != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicWidth = i8 - (drawable.getIntrinsicWidth() / 2);
                    drawable2 = this.f59558d;
                    if (drawable2 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    if (drawable2.getIntrinsicWidth() % 5 == 0) {
                        i9 = 1;
                    } else {
                        i9 = 0;
                    }
                    i10 = intrinsicWidth - i9;
                    drawable3 = this.f59558d;
                    if (drawable3 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    int i22 = this.f59559e;
                    drawable3.setBounds(i10, i7 + i22, i8, iB2 - i22);
                    drawable4 = this.f59558d;
                    if (drawable4 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    drawable4.draw(canvas);
                    if (z2) {
                        continue;
                    } else {
                        i11 = rect2.left;
                        drawable5 = this.f59558d;
                        if (drawable5 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        intrinsicWidth2 = (drawable5.getIntrinsicWidth() / 2) + i11;
                        drawable6 = this.f59558d;
                        if (drawable6 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        int i23 = this.f59559e;
                        drawable6.setBounds(i11, i7 + i23, intrinsicWidth2, iB2 - i23);
                        drawable7 = this.f59558d;
                        if (drawable7 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable7.draw(canvas);
                    }
                }
                i19++;
                i6 = 0;
                if (i4 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                f3 = ((i4 - 1) - i6) / i4;
                iB2 = rect2.bottom;
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f16 = i5;
                    f4 = f16 / 2.0f;
                    f5 = f16 * f3;
                    drawable8 = this.f59558d;
                    if (drawable8 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicHeight = drawable8.getIntrinsicHeight();
                    if (f5 >= f4) {
                        f7 = f5 - f4;
                        f8 = intrinsicHeight;
                        f9 = f8 / 2.0f;
                        i13 = rect2.bottom;
                        if (f7 > f9) {
                            i7 = iB;
                            iA = (intrinsicHeight / 2) + (i13 - c.a((((double) f3) - 0.5d) * ((double) i5)));
                            iB3 = iA - intrinsicHeight;
                            drawable13 = this.f59558d;
                            if (drawable13 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable13.setBounds(iF, iB3, iG, iA);
                            drawable14 = this.f59558d;
                            if (drawable14 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable14.draw(canvas);
                            iB2 = iB3;
                        } else {
                            i7 = iB;
                            iB2 = i13 - c.b(f3 * f8);
                            drawable11 = this.f59558d;
                            if (drawable11 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable11.setBounds(iF, iB2, iG, i13);
                            drawable12 = this.f59558d;
                            if (drawable12 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable12.draw(canvas);
                        }
                    } else {
                        i7 = iB;
                        f6 = intrinsicHeight;
                        if (f4 - f5 < f6 / 2.0f) {
                            i12 = rect2.bottom;
                            iB3 = i12 - c.b(f3 * f6);
                            drawable9 = this.f59558d;
                            if (drawable9 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable9.setBounds(iF, iB3, iG, i12);
                            drawable10 = this.f59558d;
                            if (drawable10 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable10.draw(canvas);
                            iB2 = iB3;
                        }
                    }
                } else {
                    i7 = iB;
                }
                if (i19 < dVar.V2.f59564f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (bVar.f59565g > 0) {
                    i8 = rect2.right;
                    drawable = this.f59558d;
                    if (drawable != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicWidth = i8 - (drawable.getIntrinsicWidth() / 2);
                    drawable2 = this.f59558d;
                    if (drawable2 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    if (drawable2.getIntrinsicWidth() % 5 == 0) {
                        i9 = 1;
                    } else {
                        i9 = 0;
                    }
                    i10 = intrinsicWidth - i9;
                    drawable3 = this.f59558d;
                    if (drawable3 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    int i24 = this.f59559e;
                    drawable3.setBounds(i10, i7 + i24, i8, iB2 - i24);
                    drawable4 = this.f59558d;
                    if (drawable4 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    drawable4.draw(canvas);
                    if (z2) {
                        i11 = rect2.left;
                        drawable5 = this.f59558d;
                        if (drawable5 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        intrinsicWidth2 = (drawable5.getIntrinsicWidth() / 2) + i11;
                        drawable6 = this.f59558d;
                        if (drawable6 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        int i25 = this.f59559e;
                        drawable6.setBounds(i11, i7 + i25, intrinsicWidth2, iB2 - i25);
                        drawable7 = this.f59558d;
                        if (drawable7 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable7.draw(canvas);
                    } else {
                        continue;
                    }
                }
                i19++;
                i2 = 0;
                if (i20 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                f2 = i2 / i20;
                iB = rect2.top;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f17 = i21;
                    f10 = f2 * f17;
                    f11 = f17 / 2.0f;
                    drawable15 = this.f59558d;
                    if (drawable15 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicHeight2 = drawable15.getIntrinsicHeight();
                    if (f10 >= f11) {
                        i3 = childCount;
                        f12 = intrinsicHeight2;
                        if (f11 - f10 < f12 / 2.0f) {
                            i14 = rect2.top;
                            iB = c.b(f2 * f12) + i14;
                            drawable16 = this.f59558d;
                            if (drawable16 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable16.setBounds(iF3, i14, iG3, iB);
                            drawable17 = this.f59558d;
                            if (drawable17 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable17.draw(canvas);
                        }
                    } else if (f10 - f11 > intrinsicHeight2 / 2.0f) {
                        i3 = childCount;
                        iA2 = (c.a(((double) i21) * (((double) f2) - 0.5d)) + rect2.top) - (intrinsicHeight2 / 2);
                        iB = iA2 + intrinsicHeight2;
                        drawable21 = this.f59558d;
                        if (drawable21 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable21.setBounds(iF3, iA2, iG3, iB);
                        drawable22 = this.f59558d;
                        if (drawable22 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable22.draw(canvas);
                    } else {
                        i3 = childCount;
                        drawable18 = this.f59558d;
                        if (drawable18 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        int intrinsicHeight4 = drawable18.getIntrinsicHeight();
                        if (i19 > 0) {
                            childAt = recyclerView.getChildAt(i19 - 1);
                        } else {
                            childAt = null;
                        }
                        rect = this.f59557c;
                        if (childAt != null) {
                            RecyclerView.T(rect, childAt);
                        }
                        i15 = rect.bottom;
                        numValueOf = Integer.valueOf(i15);
                        if (i15 == 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = Integer.MAX_VALUE;
                        }
                        if (i19 < dVar.V2.f59564f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        iF2 = f(z3);
                        iG2 = g(h(recyclerView, i19));
                        i16 = bVar.f59564f;
                        if (i16 > 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        i17 = i19 % i16;
                        if (i16 <= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        f13 = i17 / i16;
                        iMin = Math.min(rect2.top, iIntValue);
                        int iB6 = c.b(intrinsicHeight4 * f13) + iMin;
                        if (f13 == 0.5f) {
                            i18 = 1;
                        } else {
                            i18 = 0;
                        }
                        iB = iB6 - i18;
                        drawable19 = this.f59558d;
                        if (drawable19 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable19.setBounds(iF2, iMin, iG2, iB);
                        drawable20 = this.f59558d;
                        if (drawable20 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable20.draw(canvas);
                        i17 = 0;
                        if (i16 <= 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        f13 = i17 / i16;
                        iMin = Math.min(rect2.top, iIntValue);
                        int iB7 = c.b(intrinsicHeight4 * f13) + iMin;
                        if (f13 == 0.5f) {
                            i18 = 1;
                        } else {
                            i18 = 0;
                        }
                        iB = iB7 - i18;
                        drawable19 = this.f59558d;
                        if (drawable19 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable19.setBounds(iF2, iMin, iG2, iB);
                        drawable20 = this.f59558d;
                        if (drawable20 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable20.draw(canvas);
                    }
                } else {
                    i3 = childCount;
                }
                if (i19 < dVar.V2.f59564f) {
                    z = true;
                } else {
                    z = false;
                }
                iF = f(z);
                iG = g(h(recyclerView, i19));
                i4 = bVar.f59564f;
                i5 = bVar.f59562d;
                if (i4 > 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                i6 = i19 % i4;
                if (i4 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                f3 = ((i4 - 1) - i6) / i4;
                iB2 = rect2.bottom;
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f18 = i5;
                    f4 = f18 / 2.0f;
                    f5 = f18 * f3;
                    drawable8 = this.f59558d;
                    if (drawable8 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicHeight = drawable8.getIntrinsicHeight();
                    if (f5 >= f4) {
                        f7 = f5 - f4;
                        f8 = intrinsicHeight;
                        f9 = f8 / 2.0f;
                        i13 = rect2.bottom;
                        if (f7 > f9) {
                            i7 = iB;
                            iA = (intrinsicHeight / 2) + (i13 - c.a((((double) f3) - 0.5d) * ((double) i5)));
                            iB3 = iA - intrinsicHeight;
                            drawable13 = this.f59558d;
                            if (drawable13 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable13.setBounds(iF, iB3, iG, iA);
                            drawable14 = this.f59558d;
                            if (drawable14 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable14.draw(canvas);
                            iB2 = iB3;
                        } else {
                            i7 = iB;
                            iB2 = i13 - c.b(f3 * f8);
                            drawable11 = this.f59558d;
                            if (drawable11 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable11.setBounds(iF, iB2, iG, i13);
                            drawable12 = this.f59558d;
                            if (drawable12 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable12.draw(canvas);
                        }
                    } else {
                        i7 = iB;
                        f6 = intrinsicHeight;
                        if (f4 - f5 < f6 / 2.0f) {
                            i12 = rect2.bottom;
                            iB3 = i12 - c.b(f3 * f6);
                            drawable9 = this.f59558d;
                            if (drawable9 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable9.setBounds(iF, iB3, iG, i12);
                            drawable10 = this.f59558d;
                            if (drawable10 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable10.draw(canvas);
                            iB2 = iB3;
                        }
                    }
                } else {
                    i7 = iB;
                }
                if (i19 < dVar.V2.f59564f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (bVar.f59565g > 0) {
                    i8 = rect2.right;
                    drawable = this.f59558d;
                    if (drawable != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicWidth = i8 - (drawable.getIntrinsicWidth() / 2);
                    drawable2 = this.f59558d;
                    if (drawable2 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    if (drawable2.getIntrinsicWidth() % 5 == 0) {
                        i9 = 1;
                    } else {
                        i9 = 0;
                    }
                    i10 = intrinsicWidth - i9;
                    drawable3 = this.f59558d;
                    if (drawable3 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    int i26 = this.f59559e;
                    drawable3.setBounds(i10, i7 + i26, i8, iB2 - i26);
                    drawable4 = this.f59558d;
                    if (drawable4 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    drawable4.draw(canvas);
                    if (z2) {
                        i11 = rect2.left;
                        drawable5 = this.f59558d;
                        if (drawable5 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        intrinsicWidth2 = (drawable5.getIntrinsicWidth() / 2) + i11;
                        drawable6 = this.f59558d;
                        if (drawable6 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        int i27 = this.f59559e;
                        drawable6.setBounds(i11, i7 + i27, intrinsicWidth2, iB2 - i27);
                        drawable7 = this.f59558d;
                        if (drawable7 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable7.draw(canvas);
                    } else {
                        continue;
                    }
                }
                i19++;
                i6 = 0;
                if (i4 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                f3 = ((i4 - 1) - i6) / i4;
                iB2 = rect2.bottom;
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float f19 = i5;
                    f4 = f19 / 2.0f;
                    f5 = f19 * f3;
                    drawable8 = this.f59558d;
                    if (drawable8 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicHeight = drawable8.getIntrinsicHeight();
                    if (f5 >= f4) {
                        f7 = f5 - f4;
                        f8 = intrinsicHeight;
                        f9 = f8 / 2.0f;
                        i13 = rect2.bottom;
                        if (f7 > f9) {
                            i7 = iB;
                            iA = (intrinsicHeight / 2) + (i13 - c.a((((double) f3) - 0.5d) * ((double) i5)));
                            iB3 = iA - intrinsicHeight;
                            drawable13 = this.f59558d;
                            if (drawable13 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable13.setBounds(iF, iB3, iG, iA);
                            drawable14 = this.f59558d;
                            if (drawable14 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable14.draw(canvas);
                            iB2 = iB3;
                        } else {
                            i7 = iB;
                            iB2 = i13 - c.b(f3 * f8);
                            drawable11 = this.f59558d;
                            if (drawable11 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable11.setBounds(iF, iB2, iG, i13);
                            drawable12 = this.f59558d;
                            if (drawable12 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable12.draw(canvas);
                        }
                    } else {
                        i7 = iB;
                        f6 = intrinsicHeight;
                        if (f4 - f5 < f6 / 2.0f) {
                            i12 = rect2.bottom;
                            iB3 = i12 - c.b(f3 * f6);
                            drawable9 = this.f59558d;
                            if (drawable9 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable9.setBounds(iF, iB3, iG, i12);
                            drawable10 = this.f59558d;
                            if (drawable10 != null) {
                                Intrinsics.l("mDivider");
                                throw null;
                            }
                            drawable10.draw(canvas);
                            iB2 = iB3;
                        }
                    }
                } else {
                    i7 = iB;
                }
                if (i19 < dVar.V2.f59564f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (bVar.f59565g > 0) {
                    i8 = rect2.right;
                    drawable = this.f59558d;
                    if (drawable != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    intrinsicWidth = i8 - (drawable.getIntrinsicWidth() / 2);
                    drawable2 = this.f59558d;
                    if (drawable2 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    if (drawable2.getIntrinsicWidth() % 5 == 0) {
                        i9 = 1;
                    } else {
                        i9 = 0;
                    }
                    i10 = intrinsicWidth - i9;
                    drawable3 = this.f59558d;
                    if (drawable3 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    int i28 = this.f59559e;
                    drawable3.setBounds(i10, i7 + i28, i8, iB2 - i28);
                    drawable4 = this.f59558d;
                    if (drawable4 != null) {
                        Intrinsics.l("mDivider");
                        throw null;
                    }
                    drawable4.draw(canvas);
                    if (z2) {
                        i11 = rect2.left;
                        drawable5 = this.f59558d;
                        if (drawable5 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        intrinsicWidth2 = (drawable5.getIntrinsicWidth() / 2) + i11;
                        drawable6 = this.f59558d;
                        if (drawable6 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        int i29 = this.f59559e;
                        drawable6.setBounds(i11, i7 + i29, intrinsicWidth2, iB2 - i29);
                        drawable7 = this.f59558d;
                        if (drawable7 != null) {
                            Intrinsics.l("mDivider");
                            throw null;
                        }
                        drawable7.draw(canvas);
                    } else {
                        continue;
                    }
                }
                i19++;
            }
            canvas.restore();
        }
    }

    public final int f(boolean z) {
        int i2 = this.b.left + this.f59559e;
        b bVar = this.f59556a.V2;
        return i2 + (z ? bVar.f59560a : bVar.f59561c / 2);
    }

    public final int g(boolean z) {
        int i2 = this.b.right - this.f59559e;
        b bVar = this.f59556a.V2;
        return i2 - (z ? bVar.b : bVar.f59561c / 2);
    }

    public final boolean h(RecyclerView recyclerView, int i2) {
        b bVar = this.f59556a.V2;
        return ((recyclerView.getChildCount() - 1) - i2 < bVar.f59564f && !(i2 < bVar.f59564f)) || (bVar.f59565g == 1);
    }
}
