package com.example.widget_inline_filters.databinding;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.v0;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.smoothlayoutmanager.SwiggySmoothLinearLayoutManager;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.listingkit.f;
import in.swiggy.android.mxn.GridWidgetOutline;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import in.swiggy.android.view.filtergroup.u;
import in.swiggy.android.widget.inlineFilters.viewmodels.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final ConstraintLayout A;
    public final GridWidgetOutline B;
    public g C;
    public final ConstraintLayout D;
    public long E;
    public final androidx.compose.runtime.internal.b w;
    public final in.swiggy.android.widget.commons.databinding.d x;
    public final c y;
    public final SwiggyCommonRecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        F = zVar;
        zVar.Q(2, new String[]{"card_header_dynamic_image_dls", "layout_facet_tabs_grid"}, new int[]{5, 6}, new int[]{in.swiggy.android.widget.commons.g.card_header_dynamic_image_dls, com.example.widget_inline_filters.d.layout_facet_tabs_grid});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(com.example.widget_inline_filters.c.background_stub, 3);
    }

    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 7, F, G);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        in.swiggy.android.widget.commons.databinding.d dVar = (in.swiggy.android.widget.commons.databinding.d) objArrX[5];
        c cVar = (c) objArrX[6];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        GridWidgetOutline gridWidgetOutline = (GridWidgetOutline) objArrX[1];
        super(8, view, gVar);
        this.w = bVar;
        this.x = dVar;
        this.y = cVar;
        this.z = swiggyCommonRecyclerView;
        this.A = constraintLayout;
        this.B = gridWidgetOutline;
        this.E = -1L;
        bVar.f6555e = this;
        if (dVar != null) {
            dVar.f10148k = this;
        }
        if (cVar != null) {
            cVar.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
        this.D = constraintLayout2;
        constraintLayout2.setTag(null);
        gridWidgetOutline.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (g) obj;
        synchronized (this) {
            this.E |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0207 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0209  */
    /* JADX WARN: Code duplicated, block: B:108:0x0214  */
    /* JADX WARN: Code duplicated, block: B:110:0x0219  */
    /* JADX WARN: Code duplicated, block: B:111:0x021c  */
    /* JADX WARN: Code duplicated, block: B:113:0x021f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0221  */
    /* JADX WARN: Code duplicated, block: B:116:0x022a  */
    /* JADX WARN: Code duplicated, block: B:117:0x022f  */
    /* JADX WARN: Code duplicated, block: B:120:0x023d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x023f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0242  */
    /* JADX WARN: Code duplicated, block: B:125:0x0249  */
    /* JADX WARN: Code duplicated, block: B:126:0x0250  */
    /* JADX WARN: Code duplicated, block: B:129:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0259  */
    /* JADX WARN: Code duplicated, block: B:132:0x025e  */
    /* JADX WARN: Code duplicated, block: B:135:0x028f  */
    /* JADX WARN: Code duplicated, block: B:152:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:155:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:157:0x0306  */
    /* JADX WARN: Code duplicated, block: B:160:0x0317  */
    /* JADX WARN: Code duplicated, block: B:161:0x0329  */
    /* JADX WARN: Code duplicated, block: B:164:0x0333  */
    /* JADX WARN: Code duplicated, block: B:167:0x0346  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:170:0x035d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0386  */
    /* JADX WARN: Code duplicated, block: B:176:0x038c  */
    /* JADX WARN: Code duplicated, block: B:178:0x039f  */
    /* JADX WARN: Code duplicated, block: B:180:0x03bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:182:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:185:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:189:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:190:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:195:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:196:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:199:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:202:0x0409  */
    /* JADX WARN: Code duplicated, block: B:208:0x042a A[LOOP:2: B:206:0x0424->B:208:0x042a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:211:0x0487  */
    /* JADX WARN: Code duplicated, block: B:213:0x048b  */
    /* JADX WARN: Code duplicated, block: B:216:0x049c  */
    /* JADX WARN: Code duplicated, block: B:219:0x04af  */
    /* JADX WARN: Code duplicated, block: B:222:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:224:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:225:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:227:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:230:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:236:0x0502 A[LOOP:4: B:234:0x04fc->B:236:0x0502, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x051f  */
    /* JADX WARN: Code duplicated, block: B:240:0x0522  */
    /* JADX WARN: Code duplicated, block: B:243:0x052f  */
    /* JADX WARN: Code duplicated, block: B:246:0x053c  */
    /* JADX WARN: Code duplicated, block: B:249:0x0549  */
    /* JADX WARN: Code duplicated, block: B:252:0x0563  */
    /* JADX WARN: Code duplicated, block: B:261:0x0411 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0403 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x04e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e5  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        LayerDrawable layerDrawable;
        int i2;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        in.swiggy.android.widget.commons.cardheader.b bVar;
        int i3;
        int i4;
        int iF;
        int i5;
        int i6;
        int i7;
        in.swiggy.android.feature.home.stackedwidget.c cVar;
        f fVar;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        FilterUiType filterUiType;
        q qVar;
        in.swiggy.android.widget.inlineFilters.viewmodels.c cVar2;
        in.swiggy.android.mxn.f fVar2;
        boolean z2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        int i16;
        boolean z4;
        z zVar;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        v0 adapter;
        in.swiggy.android.adapter.b bVar2;
        in.swiggy.android.adapter.b bVar3;
        ArrayList<u> arrayList;
        ArrayList arrayList2;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView2;
        v0 adapter2;
        in.swiggy.android.adapter.b bVar4;
        Object tag;
        Collection collection;
        ArrayList<u> arrayList3;
        ArrayList arrayList4;
        HashMap map;
        ComponentCallbacks2 componentCallbacks2Q;
        boolean z5;
        in.swiggy.android.commonsui.rv.c cVarD;
        in.swiggy.android.commonsui.interfaces.a aVar;
        int i17;
        f fVar3;
        in.swiggy.android.mxn.f fVar4;
        FilterUiType filterUiType2;
        in.swiggy.android.widget.commons.cardheader.b bVar5;
        int i18;
        int i19;
        int i20;
        int i21;
        int iIntValue;
        int i22;
        int i23;
        boolean z6;
        long j8;
        long j9;
        long j10;
        in.swiggy.android.widget.inlineFilters.viewmodels.c cVar3;
        q qVar2;
        ObservableField observableField;
        in.swiggy.android.widget.inlineFilters.models.c cVarK0;
        boolean z7;
        in.swiggy.android.mxn.grid.nativemxn.c cVar4;
        long j11;
        GradientStyle gradientStyle;
        int i24;
        int i25;
        int i26;
        int i27;
        Integer num;
        GradientDrawable.Orientation orientation;
        List<String> colours;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        g gVar2 = this.C;
        if ((975 & j2) != 0) {
            if ((j2 & 769) == 0) {
                i11 = 0;
            } else {
                ObservableInt observableInt = gVar2 != null ? gVar2.C : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i11 = observableInt.b;
                } else {
                    i11 = 0;
                }
            }
            long j12 = j2 & 768;
            if (j12 != 0) {
                if (gVar2 != null) {
                    in.swiggy.android.mxn.grid.nativemxn.c cVarM0 = gVar2.M0();
                    j3 = 896;
                    fVar3 = (f) gVar2.E.getF87262a();
                    cVar = (in.swiggy.android.feature.home.stackedwidget.c) gVar2.H.getF87262a();
                    j4 = 832;
                    fVar4 = (in.swiggy.android.mxn.f) gVar2.N.getF87262a();
                    filterUiType2 = gVar2.D;
                    j5 = 2048;
                    bVar5 = (in.swiggy.android.widget.commons.cardheader.b) gVar2.L.getF87262a();
                    gVar = (in.swiggy.android.widget.commons.cardheader.g) gVar2.M.getF87262a();
                    cVar4 = cVarM0;
                } else {
                    j3 = 896;
                    j4 = 832;
                    j5 = 2048;
                    fVar3 = null;
                    cVar = null;
                    fVar4 = null;
                    filterUiType2 = null;
                    bVar5 = null;
                    gVar = null;
                    cVar4 = null;
                }
                j6 = 776;
                if (cVar4 != null) {
                    i8 = cVar4.f59439d;
                    i9 = cVar4.f59442g;
                    ArrayList arrayList5 = new ArrayList();
                    GradientStyle gradientStyle2 = cVar4.n;
                    if (gradientStyle2 != null && (colours = gradientStyle2.getColours()) != null) {
                        Iterator<T> it = colours.iterator();
                        while (it.hasNext()) {
                            arrayList5.add(Integer.valueOf(e.Q((String) it.next(), 0)));
                            j2 = j2;
                        }
                    }
                    j11 = j2;
                    if (arrayList5.isEmpty()) {
                        layerDrawable = new LayerDrawable(new Drawable[0]);
                    } else {
                        if (arrayList5.size() == 1) {
                            arrayList5.add(arrayList5.get(0));
                        }
                        int angle = (((gradientStyle2 != null ? gradientStyle2.getAngle() : 270) % 360) + 360) % 360;
                        if (angle == 0) {
                            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                        } else if (angle == 45) {
                            orientation = GradientDrawable.Orientation.BL_TR;
                        } else if (angle == 90) {
                            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                        } else if (angle == 135) {
                            orientation = GradientDrawable.Orientation.BR_TL;
                        } else if (angle == 180) {
                            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                        } else if (angle == 225) {
                            orientation = GradientDrawable.Orientation.TR_BL;
                        } else if (angle != 270) {
                            orientation = angle != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
                        } else {
                            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                        }
                        GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.D0(arrayList5));
                        gradientDrawable.setShape(0);
                        layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
                    }
                    GradientStyle gradientStyle3 = cVar4.n;
                    i24 = cVar4.f59443h;
                    i25 = cVar4.o;
                    i20 = cVar4.f59438c;
                    i3 = cVar4.f59437a;
                    num = cVar4.f59441f;
                    iIntValue = ((Number) cVar4.t.getF87262a()).intValue();
                    i22 = cVar4.p;
                    int i28 = cVar4.b;
                    int i29 = cVar4.f59440e;
                    i26 = i28;
                    gradientStyle = gradientStyle3;
                    i27 = i29;
                } else {
                    j11 = j2;
                    gradientStyle = null;
                    i24 = 0;
                    layerDrawable = null;
                    i25 = 0;
                    i26 = 0;
                    i8 = 0;
                    i9 = 0;
                    i27 = 0;
                    i20 = 0;
                    i3 = 0;
                    num = null;
                    iIntValue = 0;
                    i22 = 0;
                }
                boolean z8 = gradientStyle != null;
                iF = z.F(num);
                if (j12 != 0) {
                    j11 |= z8 ? 8192L : 4096L;
                }
                i2 = z8 ? 0 : 8;
                int i30 = i25;
                i17 = i24;
                j2 = j11;
                i21 = i27;
                i19 = i26;
                i18 = i30;
            } else {
                j3 = 896;
                j4 = 832;
                j5 = 2048;
                j6 = 776;
                layerDrawable = null;
                i17 = 0;
                fVar3 = null;
                cVar = null;
                fVar4 = null;
                filterUiType2 = null;
                bVar5 = null;
                gVar = null;
                i18 = 0;
                i8 = 0;
                i9 = 0;
                i2 = 0;
                i19 = 0;
                i20 = 0;
                i21 = 0;
                i3 = 0;
                iF = 0;
                iIntValue = 0;
                i22 = 0;
            }
            long j13 = j2;
            if ((j2 & 770) == 0) {
                i23 = 0;
            } else {
                ObservableInt observableInt2 = gVar2 != null ? gVar2.y : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i23 = observableInt2.b;
                } else {
                    i23 = 0;
                }
            }
            if ((j13 & 772) != 0) {
                ObservableBoolean observableBoolean = gVar2 != null ? gVar2.B : null;
                i10 = i23;
                R(2, observableBoolean);
                z6 = observableBoolean != null ? observableBoolean.b : false;
                j8 = j13 & j6;
                if (j8 != 0) {
                    if (gVar2 != null) {
                        cVarK0 = gVar2.K0();
                    } else {
                        cVarK0 = null;
                    }
                    if (cVarK0 != null) {
                        z7 = cVarK0.b;
                    } else {
                        z7 = false;
                    }
                    if (j8 != 0) {
                        if (z7) {
                            j13 |= j5;
                        } else {
                            j13 |= FileUtils.ONE_KB;
                        }
                    }
                    long j14 = j13;
                    z2 = z7;
                    j9 = j14;
                } else {
                    z6 = z6;
                    j9 = j13;
                    z2 = false;
                }
                j10 = j9;
                if ((j9 & j4) == 0) {
                    cVar3 = null;
                } else {
                    if (gVar2 != null) {
                        observableField = gVar2.z;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        cVar3 = (in.swiggy.android.widget.inlineFilters.viewmodels.c) observableField.e();
                    } else {
                        cVar3 = null;
                    }
                }
                if ((j10 & j3) != 0) {
                    if (gVar2 != null) {
                        qVar2 = gVar2.A;
                    } else {
                        qVar2 = null;
                    }
                    T(7, qVar2);
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                filterUiType = filterUiType2;
                i6 = i17;
                bVar = bVar5;
                i7 = i20;
                int i31 = i18;
                fVar = fVar3;
                i4 = i19;
                j7 = j10;
                i14 = i22;
                fVar2 = fVar4;
                i5 = i21;
                z = z6;
                i13 = iIntValue;
                cVar2 = cVar3;
                i12 = i31;
            } else {
                i10 = i23;
            }
            j8 = j13 & j6;
            if (j8 != 0) {
                if (gVar2 != null) {
                    cVarK0 = gVar2.K0();
                } else {
                    cVarK0 = null;
                }
                if (cVarK0 != null) {
                    z7 = cVarK0.b;
                } else {
                    z7 = false;
                }
                if (j8 != 0) {
                    if (z7) {
                        j13 |= j5;
                    } else {
                        j13 |= FileUtils.ONE_KB;
                    }
                }
                long j15 = j13;
                z2 = z7;
                j9 = j15;
            } else {
                z6 = z6;
                j9 = j13;
                z2 = false;
            }
            j10 = j9;
            if ((j9 & j4) == 0) {
                cVar3 = null;
            } else {
                if (gVar2 != null) {
                    observableField = gVar2.z;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    cVar3 = (in.swiggy.android.widget.inlineFilters.viewmodels.c) observableField.e();
                } else {
                    cVar3 = null;
                }
            }
            if ((j10 & j3) != 0) {
                if (gVar2 != null) {
                    qVar2 = gVar2.A;
                } else {
                    qVar2 = null;
                }
                T(7, qVar2);
                qVar = qVar2;
            } else {
                qVar = null;
            }
            filterUiType = filterUiType2;
            i6 = i17;
            bVar = bVar5;
            i7 = i20;
            int i32 = i18;
            fVar = fVar3;
            i4 = i19;
            j7 = j10;
            i14 = i22;
            fVar2 = fVar4;
            i5 = i21;
            z = z6;
            i13 = iIntValue;
            cVar2 = cVar3;
            i12 = i32;
        } else {
            j3 = 896;
            j4 = 832;
            j5 = 2048;
            j6 = 776;
            j7 = j2;
            layerDrawable = null;
            i2 = 0;
            gVar = null;
            bVar = null;
            i3 = 0;
            i4 = 0;
            iF = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            cVar = null;
            fVar = null;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            z = false;
            i11 = 0;
            filterUiType = null;
            qVar = null;
            cVar2 = null;
            fVar2 = null;
            z2 = false;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if ((j7 & j5) != 0) {
            ObservableBoolean observableBoolean2 = gVar2 != null ? gVar2.s : null;
            i15 = iF;
            R(3, observableBoolean2);
            z3 = observableBoolean2 != null ? observableBoolean2.b : false;
            i16 = ((j7 & j6) > 0L ? 1 : ((j7 & j6) == 0L ? 0 : -1));
            if (i16 != 0 || !z2) {
                z3 = false;
            }
            z4 = z3;
            if ((j7 & 768) != 0) {
                if (!this.w.m()) {
                    m.d((ViewStub) this.w.f6552a, i2);
                }
                if (this.w.m()) {
                    ((z) this.w.b).N(72, Integer.valueOf(i12));
                }
                if (this.w.m()) {
                    ((z) this.w.b).N(70, layerDrawable);
                }
                if (this.w.m()) {
                    ((z) this.w.b).N(71, Integer.valueOf(i13));
                }
                if (this.w.m()) {
                    ((z) this.w.b).N(73, Integer.valueOf(i14));
                }
                this.x.Z(bVar);
                this.x.d0(gVar);
                swiggyCommonRecyclerView2 = this.z;
                swiggyCommonRecyclerView2.getClass();
                filterUiType.getClass();
                if (filterUiType == FilterUiType.New) {
                    if (swiggyCommonRecyclerView2.getAdapter() == null) {
                        map = (HashMap) in.swiggy.android.filtergroup.c.f50702d.getF87262a();
                        map.getClass();
                        if (!(swiggyCommonRecyclerView2.getAdapter() instanceof in.swiggy.android.adapter.b)) {
                            swiggyCommonRecyclerView2.setLayoutManager(new SwiggySmoothLinearLayoutManager(swiggyCommonRecyclerView2.getContext(), 0));
                            Context context = swiggyCommonRecyclerView2.getContext();
                            context.getClass();
                            componentCallbacks2Q = e.q(context);
                            z5 = componentCallbacks2Q instanceof in.swiggy.android.commonsui.interfaces.a;
                            if (z5) {
                                if (z5) {
                                    aVar = (in.swiggy.android.commonsui.interfaces.a) componentCallbacks2Q;
                                } else {
                                    aVar = null;
                                }
                                if (aVar != null) {
                                    cVarD = aVar.D();
                                } else {
                                    cVarD = null;
                                }
                            } else {
                                cVarD = null;
                            }
                            in.swiggy.android.adapter.b bVar6 = new in.swiggy.android.adapter.b(map, cVarD);
                            swiggyCommonRecyclerView2.setAdapter(bVar6);
                            bVar6.f29930f = new WeakReference(swiggyCommonRecyclerView2);
                        }
                    }
                    adapter2 = swiggyCommonRecyclerView2.getAdapter();
                    if (adapter2 instanceof in.swiggy.android.adapter.b) {
                        bVar4 = (in.swiggy.android.adapter.b) adapter2;
                    } else {
                        bVar4 = null;
                    }
                    if (bVar4 != null) {
                        tag = swiggyCommonRecyclerView2.getTag(-201);
                        if (tag instanceof Collection) {
                            collection = (Collection) tag;
                        } else {
                            collection = null;
                        }
                        if (collection != null) {
                            arrayList3 = new ArrayList();
                            for (Object obj : collection) {
                                if (obj instanceof u) {
                                    arrayList3.add(obj);
                                }
                            }
                            arrayList4 = new ArrayList(b0.q(arrayList3, 10));
                            for (u uVar : arrayList3) {
                                Context context2 = swiggyCommonRecyclerView2.getContext();
                                context2.getClass();
                                arrayList4.add(in.swiggy.android.utils.m.d(context2, uVar));
                            }
                            bVar4.f29932h = false;
                            bVar4.w(arrayList4);
                        }
                    }
                }
                in.swiggy.android.commonsui.bindingadapters.g.v0(this.z, cVar);
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.z, fVar);
                v.F(this.z, i9);
                v.A(this.z, i6);
                this.A.setBackgroundColor(i3);
                v.E(this.A, i4);
                v.F(this.A, i7);
                v.B(this.A, i8);
                v.A(this.A, i5);
                this.D.setBackgroundColor(i15);
                this.B.setDataModel(fVar2);
            } else {
                i16 = i16;
            }
            if (i16 != 0) {
                this.x.a0(Boolean.valueOf(z4));
            }
            if ((j7 & 512) != 0) {
                this.x.c0(Boolean.TRUE);
                this.z.setOverScrollMode(2);
            }
            if ((j7 & j4) != 0) {
                this.y.Z(cVar2);
            }
            if ((j7 & j3) != 0) {
                swiggyCommonRecyclerView = this.z;
                swiggyCommonRecyclerView.getClass();
                qVar.getClass();
                adapter = swiggyCommonRecyclerView.getAdapter();
                if (adapter instanceof in.swiggy.android.adapter.b) {
                    bVar2 = (in.swiggy.android.adapter.b) adapter;
                } else {
                    bVar2 = null;
                }
                if (bVar2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : qVar) {
                        if (obj2 instanceof u) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(b0.q(arrayList, 10));
                    for (u uVar2 : arrayList) {
                        Context context3 = swiggyCommonRecyclerView.getContext();
                        context3.getClass();
                        arrayList2.add(in.swiggy.android.utils.m.d(context3, uVar2));
                    }
                    bVar2.f29932h = false;
                    bVar2.w(arrayList2);
                    bVar3 = bVar2;
                } else {
                    bVar3 = null;
                }
                if (bVar3 == null) {
                    swiggyCommonRecyclerView.setTag(-201, qVar);
                }
            }
            if ((j7 & 769) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.G0(this.z, i11);
            }
            if ((j7 & 772) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.q0(this.z, z);
            }
            if ((j7 & 770) != 0) {
                in.swiggy.android.commonapp.bindingadapters.c.l0(this.z, i10, true);
            }
            this.x.h();
            this.y.h();
            zVar = (z) this.w.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        i15 = iF;
        i16 = ((j7 & j6) > 0L ? 1 : ((j7 & j6) == 0L ? 0 : -1));
        if (i16 != 0) {
            z3 = false;
        } else {
            z3 = false;
        }
        z4 = z3;
        if ((j7 & 768) != 0) {
            if (!this.w.m()) {
                m.d((ViewStub) this.w.f6552a, i2);
            }
            if (this.w.m()) {
                ((z) this.w.b).N(72, Integer.valueOf(i12));
            }
            if (this.w.m()) {
                ((z) this.w.b).N(70, layerDrawable);
            }
            if (this.w.m()) {
                ((z) this.w.b).N(71, Integer.valueOf(i13));
            }
            if (this.w.m()) {
                ((z) this.w.b).N(73, Integer.valueOf(i14));
            }
            this.x.Z(bVar);
            this.x.d0(gVar);
            swiggyCommonRecyclerView2 = this.z;
            swiggyCommonRecyclerView2.getClass();
            filterUiType.getClass();
            if (filterUiType == FilterUiType.New) {
                if (swiggyCommonRecyclerView2.getAdapter() == null) {
                    map = (HashMap) in.swiggy.android.filtergroup.c.f50702d.getF87262a();
                    map.getClass();
                    if (!(swiggyCommonRecyclerView2.getAdapter() instanceof in.swiggy.android.adapter.b)) {
                        swiggyCommonRecyclerView2.setLayoutManager(new SwiggySmoothLinearLayoutManager(swiggyCommonRecyclerView2.getContext(), 0));
                        Context context4 = swiggyCommonRecyclerView2.getContext();
                        context4.getClass();
                        componentCallbacks2Q = e.q(context4);
                        z5 = componentCallbacks2Q instanceof in.swiggy.android.commonsui.interfaces.a;
                        if (z5) {
                            cVarD = null;
                        } else {
                            if (z5) {
                                aVar = (in.swiggy.android.commonsui.interfaces.a) componentCallbacks2Q;
                            } else {
                                aVar = null;
                            }
                            if (aVar != null) {
                                cVarD = aVar.D();
                            } else {
                                cVarD = null;
                            }
                        }
                        in.swiggy.android.adapter.b bVar7 = new in.swiggy.android.adapter.b(map, cVarD);
                        swiggyCommonRecyclerView2.setAdapter(bVar7);
                        bVar7.f29930f = new WeakReference(swiggyCommonRecyclerView2);
                    }
                }
                adapter2 = swiggyCommonRecyclerView2.getAdapter();
                if (adapter2 instanceof in.swiggy.android.adapter.b) {
                    bVar4 = (in.swiggy.android.adapter.b) adapter2;
                } else {
                    bVar4 = null;
                }
                if (bVar4 != null) {
                    tag = swiggyCommonRecyclerView2.getTag(-201);
                    if (tag instanceof Collection) {
                        collection = (Collection) tag;
                    } else {
                        collection = null;
                    }
                    if (collection != null) {
                        arrayList3 = new ArrayList();
                        while (r4.hasNext()) {
                            if (obj instanceof u) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayList4 = new ArrayList(b0.q(arrayList3, 10));
                        while (r3.hasNext()) {
                            Context context5 = swiggyCommonRecyclerView2.getContext();
                            context5.getClass();
                            arrayList4.add(in.swiggy.android.utils.m.d(context5, uVar));
                        }
                        bVar4.f29932h = false;
                        bVar4.w(arrayList4);
                    }
                }
            }
            in.swiggy.android.commonsui.bindingadapters.g.v0(this.z, cVar);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.z, fVar);
            v.F(this.z, i9);
            v.A(this.z, i6);
            this.A.setBackgroundColor(i3);
            v.E(this.A, i4);
            v.F(this.A, i7);
            v.B(this.A, i8);
            v.A(this.A, i5);
            this.D.setBackgroundColor(i15);
            this.B.setDataModel(fVar2);
        } else {
            i16 = i16;
        }
        if (i16 != 0) {
            this.x.a0(Boolean.valueOf(z4));
        }
        if ((j7 & 512) != 0) {
            this.x.c0(Boolean.TRUE);
            this.z.setOverScrollMode(2);
        }
        if ((j7 & j4) != 0) {
            this.y.Z(cVar2);
        }
        if ((j7 & j3) != 0) {
            swiggyCommonRecyclerView = this.z;
            swiggyCommonRecyclerView.getClass();
            qVar.getClass();
            adapter = swiggyCommonRecyclerView.getAdapter();
            if (adapter instanceof in.swiggy.android.adapter.b) {
                bVar2 = (in.swiggy.android.adapter.b) adapter;
            } else {
                bVar2 = null;
            }
            if (bVar2 != null) {
                arrayList = new ArrayList();
                while (r4.hasNext()) {
                    if (obj2 instanceof u) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList(b0.q(arrayList, 10));
                while (r3.hasNext()) {
                    Context context6 = swiggyCommonRecyclerView.getContext();
                    context6.getClass();
                    arrayList2.add(in.swiggy.android.utils.m.d(context6, uVar2));
                }
                bVar2.f29932h = false;
                bVar2.w(arrayList2);
                bVar3 = bVar2;
            } else {
                bVar3 = null;
            }
            if (bVar3 == null) {
                swiggyCommonRecyclerView.setTag(-201, qVar);
            }
        }
        if ((j7 & 769) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.G0(this.z, i11);
        }
        if ((j7 & 772) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.z, z);
        }
        if ((j7 & 770) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.z, i10, true);
        }
        this.x.h();
        this.y.h();
        zVar = (z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.x.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 512L;
        }
        this.x.t();
        this.y.t();
        C();
    }
}
