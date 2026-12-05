package in.swiggy.android.dodineoutwidgets.databinding;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.a1;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodineoutwidgets.views.DineoutBookingSlotsView;
import in.swiggy.android.dodineoutwidgets.views.DineoutDealStripView;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.DineoutMediaContainerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends androidx.databinding.z implements in.swiggy.android.dodineoutwidgets.generated.callback.a {
    public final DineoutMediaContainerView A;
    public final CardContainer B;
    public final DlsTextView C;
    public final AppCompatImageView D;
    public final LinearLayout E;
    public final LinearLayout F;
    public in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b G;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h H;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h I;
    public Integer J;
    public final ConstraintLayout K;
    public final w0 L;
    public long M;
    public final DineoutBookingSlotsView w;
    public final DineoutDealStripView x;
    public final LinearLayout y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, null);
        DineoutBookingSlotsView dineoutBookingSlotsView = (DineoutBookingSlotsView) objArrX[10];
        DineoutDealStripView dineoutDealStripView = (DineoutDealStripView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[9];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DineoutMediaContainerView dineoutMediaContainerView = (DineoutMediaContainerView) objArrX[2];
        CardContainer cardContainer = (CardContainer) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[8];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[3];
        this.w = dineoutBookingSlotsView;
        this.x = dineoutDealStripView;
        this.y = linearLayout;
        this.z = dlsTextView;
        this.A = dineoutMediaContainerView;
        this.B = cardContainer;
        this.C = dlsTextView2;
        this.D = appCompatImageView;
        this.E = linearLayout2;
        this.F = linearLayout3;
        this.M = -1L;
        dineoutBookingSlotsView.setTag(null);
        dineoutDealStripView.setTag(null);
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        dineoutMediaContainerView.setTag(null);
        cardContainer.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView.setTag(null);
        linearLayout2.setTag(null);
        linearLayout3.setTag(null);
        K(view);
        this.L = new w0(this, 10);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (125 == i2) {
            Z((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h) obj);
            return true;
        }
        if (225 == i2) {
            c0((in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b) obj);
            return true;
        }
        if (186 == i2) {
            a0((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h) obj);
            return true;
        }
        if (46 != i2) {
            return false;
        }
        this.J = (Integer) obj;
        synchronized (this) {
            this.M |= 64;
        }
        c(46);
        C();
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h hVar) {
        this.I = hVar;
        synchronized (this) {
            this.M |= 8;
        }
        c(125);
        C();
    }

    @Override // in.swiggy.android.dodineoutwidgets.generated.callback.a
    public final Unit a() {
        in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b bVar = this.G;
        if (bVar == null) {
            return null;
        }
        bVar.onClick();
        return null;
    }

    public final void a0(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h hVar) {
        this.H = hVar;
        synchronized (this) {
            this.M |= 32;
        }
        c(186);
        C();
    }

    public final void c0(in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b bVar) {
        this.G = bVar;
        synchronized (this) {
            this.M |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:183:0x042b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0439 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x043b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0445  */
    /* JADX WARN: Code duplicated, block: B:190:0x0448  */
    /* JADX WARN: Code duplicated, block: B:191:0x044b  */
    /* JADX WARN: Code duplicated, block: B:193:0x044e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0462  */
    /* JADX WARN: Code duplicated, block: B:196:0x048a  */
    /* JADX WARN: Code duplicated, block: B:198:0x048e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0499  */
    /* JADX WARN: Code duplicated, block: B:203:0x049c  */
    /* JADX WARN: Code duplicated, block: B:206:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:208:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:210:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:212:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:214:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:215:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:218:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:220:0x0507  */
    /* JADX WARN: Code duplicated, block: B:223:0x0511  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:73:0x0101  */
    /* JADX WARN: Code duplicated, block: B:74:0x0104  */
    /* JADX WARN: Code duplicated, block: B:78:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x0125  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int i3;
        Integer num;
        long j3;
        float f2;
        float f3;
        DoTextInfoV2 doTextInfoV2;
        boolean z;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar;
        String str;
        int i4;
        in.swiggy.android.dodineoutwidgets.models.bigtile.a aVar;
        List list;
        in.swiggy.android.dodineoutwidgets.models.bookingslots.i iVar;
        ArrayList arrayList;
        Float f4;
        ArrayList arrayList2;
        boolean z2;
        int i5;
        Float f5;
        CornerRadius cornerRadius;
        int i6;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar2;
        int i7;
        Integer num2;
        int iIntValue;
        Integer numValueOf;
        int iIntValue2;
        Integer numValueOf2;
        int i8;
        LinearLayout.LayoutParams layoutParams;
        DlsTextView dlsTextView;
        int i9;
        Integer num3;
        Integer numValueOf3;
        int iIntValue3;
        AppCompatImageView appCompatImageView;
        Integer numB0;
        float fFloatValue;
        int i10;
        in.swiggy.android.dodineoutwidgets.models.bigtile.a aVar2;
        String str2;
        DoTextInfoV2 doTextInfoV3;
        in.swiggy.android.dodineoutwidgets.models.bookingslots.i iVar2;
        int i11;
        ArrayList arrayList3;
        long j4;
        float f6;
        float f7;
        boolean z3;
        float f8;
        boolean z4;
        ObservableBoolean observableBoolean;
        ObservableFloat observableFloat;
        long j5;
        boolean z5;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h hVar = this.I;
        in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b bVar = this.G;
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h hVar2 = this.H;
        Integer num4 = this.J;
        if ((j2 & 152) == 0 || hVar == null) {
            i2 = 0;
            i3 = 0;
        } else {
            i2 = hVar.b;
            i3 = hVar.f46918a;
        }
        if ((j2 & 223) != 0) {
            long j6 = j2 & 144;
            if (j6 != 0) {
                if (bVar != null) {
                    boolean z6 = bVar.M;
                    doTextInfoV3 = bVar.N;
                    str2 = bVar.J;
                    aVar2 = bVar.P;
                    list = bVar.L;
                    arrayList = bVar.O;
                    iVar2 = bVar.K;
                    f4 = bVar.S;
                    z5 = z6;
                } else {
                    z5 = false;
                    aVar2 = null;
                    str2 = null;
                    list = null;
                    doTextInfoV3 = null;
                    arrayList = null;
                    f4 = null;
                    iVar2 = null;
                }
                if (j6 != 0) {
                    j2 |= z5 ? 2048L : FileUtils.ONE_KB;
                }
                i10 = z5 ? 0 : 8;
            } else {
                i10 = 0;
                aVar2 = null;
                str2 = null;
                list = null;
                doTextInfoV3 = null;
                arrayList = null;
                f4 = null;
                iVar2 = null;
            }
            if ((j2 & 145) != 0) {
                i11 = i10;
                ObservableFloat observableFloat2 = bVar != null ? bVar.u : null;
                num = -1;
                R(0, observableFloat2);
                float f9 = observableFloat2 != null ? observableFloat2.b : 0.0f;
                if ((j2 & 208) != 0 || bVar == null) {
                    arrayList3 = null;
                } else {
                    arrayList3 = bVar.Q;
                }
                j4 = j2 & 146;
                f6 = f9;
                if (j4 != 0) {
                    if (bVar != null) {
                        observableFloat = bVar.v;
                    } else {
                        observableFloat = null;
                    }
                    arrayList2 = arrayList3;
                    R(1, observableFloat);
                    if (observableFloat != null) {
                        f7 = observableFloat.b;
                    } else {
                        f7 = 0.0f;
                    }
                    if (f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (j4 != 0) {
                        if (z3) {
                            j5 = 512;
                        } else {
                            j5 = 256;
                        }
                        j2 |= j5;
                    }
                } else {
                    arrayList2 = arrayList3;
                    f7 = 0.0f;
                    z3 = false;
                }
                if ((j2 & 148) != 0) {
                    f8 = f7;
                    if (bVar != null) {
                        observableBoolean = bVar.w;
                    } else {
                        observableBoolean = null;
                    }
                    z2 = z3;
                    R(2, observableBoolean);
                    z4 = observableBoolean != null ? observableBoolean.b : false;
                    if ((j2 & 152) != 0 || bVar == null) {
                        aVar = aVar2;
                        str = str2;
                        i4 = i11;
                        f3 = f8;
                        f2 = f6;
                        j3 = j2;
                        cVar = null;
                        z = z4;
                        doTextInfoV2 = doTextInfoV3;
                        iVar = iVar2;
                    } else {
                        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar3 = bVar.T;
                        aVar = aVar2;
                        str = str2;
                        i4 = i11;
                        f3 = f8;
                        long j7 = j2;
                        z = z4;
                        cVar = cVar3;
                        doTextInfoV2 = doTextInfoV3;
                        iVar = iVar2;
                        f2 = f6;
                        j3 = j7;
                    }
                } else {
                    f8 = f7;
                    z2 = z3;
                }
                if ((j2 & 152) != 0) {
                    aVar = aVar2;
                    str = str2;
                    i4 = i11;
                    f3 = f8;
                    f2 = f6;
                    j3 = j2;
                    cVar = null;
                    z = z4;
                    doTextInfoV2 = doTextInfoV3;
                    iVar = iVar2;
                } else {
                    aVar = aVar2;
                    str = str2;
                    i4 = i11;
                    f3 = f8;
                    f2 = f6;
                    j3 = j2;
                    cVar = null;
                    z = z4;
                    doTextInfoV2 = doTextInfoV3;
                    iVar = iVar2;
                }
            } else {
                i11 = i10;
                num = -1;
            }
            if ((j2 & 208) != 0) {
                arrayList3 = null;
            } else {
                arrayList3 = null;
            }
            j4 = j2 & 146;
            f6 = f9;
            if (j4 != 0) {
                if (bVar != null) {
                    observableFloat = bVar.v;
                } else {
                    observableFloat = null;
                }
                arrayList2 = arrayList3;
                R(1, observableFloat);
                if (observableFloat != null) {
                    f7 = observableFloat.b;
                } else {
                    f7 = 0.0f;
                }
                if (f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (j4 != 0) {
                    if (z3) {
                        j5 = 512;
                    } else {
                        j5 = 256;
                    }
                    j2 |= j5;
                }
            } else {
                arrayList2 = arrayList3;
                f7 = 0.0f;
                z3 = false;
            }
            if ((j2 & 148) != 0) {
                f8 = f7;
                if (bVar != null) {
                    observableBoolean = bVar.w;
                } else {
                    observableBoolean = null;
                }
                z2 = z3;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & 152) != 0) {
                    aVar = aVar2;
                    str = str2;
                    i4 = i11;
                    f3 = f8;
                    f2 = f6;
                    j3 = j2;
                    cVar = null;
                    z = z4;
                    doTextInfoV2 = doTextInfoV3;
                    iVar = iVar2;
                } else {
                    aVar = aVar2;
                    str = str2;
                    i4 = i11;
                    f3 = f8;
                    f2 = f6;
                    j3 = j2;
                    cVar = null;
                    z = z4;
                    doTextInfoV2 = doTextInfoV3;
                    iVar = iVar2;
                }
            } else {
                f8 = f7;
                z2 = z3;
            }
            if ((j2 & 152) != 0) {
                aVar = aVar2;
                str = str2;
                i4 = i11;
                f3 = f8;
                f2 = f6;
                j3 = j2;
                cVar = null;
                z = z4;
                doTextInfoV2 = doTextInfoV3;
                iVar = iVar2;
            } else {
                aVar = aVar2;
                str = str2;
                i4 = i11;
                f3 = f8;
                f2 = f6;
                j3 = j2;
                cVar = null;
                z = z4;
                doTextInfoV2 = doTextInfoV3;
                iVar = iVar2;
            }
        } else {
            num = -1;
            j3 = j2;
            f2 = 0.0f;
            f3 = 0.0f;
            doTextInfoV2 = null;
            z = false;
            cVar = null;
            str = null;
            i4 = 0;
            aVar = null;
            list = null;
            iVar = null;
            arrayList = null;
            f4 = null;
            arrayList2 = null;
            z2 = false;
        }
        long j8 = j3 & 160;
        long j9 = j3 & 208;
        long j10 = j3 & 146;
        float dimension = j10 != 0 ? z2 ? f3 : this.K.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_26dp) : 0.0f;
        if ((j3 & 144) != 0) {
            this.w.setBookingSlots(iVar);
            DineoutDealStripView dineoutDealStripView = this.x;
            dineoutDealStripView.getClass();
            if (aVar == null) {
                dineoutDealStripView.setVisibility(8);
            } else {
                dineoutDealStripView.setVisibility(0);
                dineoutDealStripView.setDataModel(aVar);
            }
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.o(this.z, doTextInfoV2);
            CardContainer cardContainer = this.B;
            cardContainer.getClass();
            ViewGroup.LayoutParams layoutParams2 = cardContainer.getLayoutParams();
            androidx.constraintlayout.widget.e eVar = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
            if (eVar == null) {
                i5 = i2;
            } else {
                if (f4 != null) {
                    fFloatValue = f4.floatValue();
                    if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fFloatValue = 1.7777778f;
                    }
                } else {
                    fFloatValue = 1.7777778f;
                }
                i5 = i2;
                String strJ = a1.j("H,", fFloatValue, ":1");
                if (!Intrinsics.e(eVar.G, strJ)) {
                    eVar.G = strJ;
                    cardContainer.setLayoutParams(eVar);
                }
            }
            com.bumptech.glide.d.y0(this.C, str);
            kotlin.jvm.internal.m.d(this.C, i4);
            kotlin.jvm.internal.m.d(this.D, i4);
            LinearLayout linearLayout = this.E;
            linearLayout.getClass();
            linearLayout.removeAllViews();
            List list2 = list == 0 ? EmptyList.f87280a : list;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : list2) {
                String title = ((TextInfoV2) obj).getTitle();
                if (title != null && !StringsKt.T(title)) {
                    arrayList4.add(obj);
                }
            }
            if (arrayList4.isEmpty()) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                Context context = linearLayout.getContext();
                context.getClass();
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
                Iterator it = arrayList4.iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    Iterator it2 = it;
                    Context context2 = linearLayout.getContext();
                    context2.getClass();
                    int i14 = i12;
                    DlsTextView dlsTextView2 = new DlsTextView(context2, null, 2, null);
                    dlsTextView2.setIncludeFontPadding(false);
                    dlsTextView2.setMaxLines(1);
                    dlsTextView2.setEllipsize(TextUtils.TruncateAt.END);
                    androidx.compose.ui.contentcapture.b.j(dlsTextView2, g0.c((TextInfoV2) next));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    if (i14 > 0) {
                        layoutParams3.topMargin = dimensionPixelSize;
                    }
                    linearLayout.addView(dlsTextView2, layoutParams3);
                    i12 = i13;
                    it = it2;
                }
            }
            org.slf4j.helpers.g.m(this.F, arrayList);
        } else {
            i5 = i2;
        }
        if ((j3 & 128) != 0) {
            this.w.setMaxVisibleSlots(4);
            com.facebook.appevents.c.o0(this.K, this.L);
        }
        if (j9 != 0) {
            LinearLayout linearLayout2 = this.y;
            linearLayout2.getClass();
            linearLayout2.removeAllViews();
            if (arrayList2 == null) {
                f5 = null;
                i6 = 8;
            } else if (arrayList2.isEmpty()) {
                i6 = 8;
                f5 = null;
            } else {
                linearLayout2.setVisibility(0);
                Context context3 = linearLayout2.getContext();
                context3.getClass();
                int dimensionPixelSize2 = context3.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
                int dimensionPixelSize3 = context3.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
                Iterator it3 = arrayList2.iterator();
                int i15 = 0;
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.dodineoutwidgets.models.bigtile.c cVar4 = (in.swiggy.android.dodineoutwidgets.models.bigtile.c) next2;
                    LinearLayout linearLayout3 = new LinearLayout(context3);
                    Iterator it4 = it3;
                    linearLayout3.setOrientation(0);
                    linearLayout3.setGravity(48);
                    DoTextInfoV2 doTextInfoV4 = cVar4.f46623e;
                    int i17 = i15;
                    int i18 = cVar4.f46621c;
                    in.swiggy.android.dls.imageloading.e eVar2 = cVar4.f46620a;
                    int i19 = i3;
                    int i20 = cVar4.f46622d;
                    in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h hVar3 = hVar;
                    if (!doTextInfoV4.f79603d) {
                        doTextInfoV4 = null;
                    }
                    if (num4 != 0 || doTextInfoV4 == null || eVar2 == null) {
                        cVar2 = cVar;
                        i7 = dimensionPixelSize2;
                        if (eVar2 != null) {
                            if (i20 > 0) {
                                numValueOf3 = Integer.valueOf((int) androidx.compose.ui.contentcapture.b.d(context3, i20));
                            } else if (i20 == -1) {
                                numValueOf3 = num;
                            } else {
                                numValueOf3 = null;
                            }
                            if (numValueOf3 != null) {
                                iIntValue3 = numValueOf3.intValue();
                                appCompatImageView = new AppCompatImageView(context3);
                                appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                numB0 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.b0(context3, i20, dimensionPixelSize3);
                                if (numB0 != null) {
                                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, numB0.intValue());
                                    layoutParams4.setMarginEnd(i7);
                                    linearLayout3.addView(appCompatImageView, layoutParams4);
                                    eVar2.f45174c.a(eVar2.b.b(iIntValue3, -1, eVar2.f45173a), appCompatImageView, new in.swiggy.android.mndutils.n(appCompatImageView, null, false, 18));
                                }
                            }
                        } else {
                            num2 = cVar4.b;
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                                numValueOf = Integer.valueOf(i18);
                                if (i18 <= 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    iIntValue2 = numValueOf.intValue();
                                    numValueOf2 = Integer.valueOf(i20);
                                    if (i20 <= 0) {
                                        numValueOf2 = null;
                                    }
                                    if (numValueOf2 != null) {
                                        int iIntValue4 = numValueOf2.intValue();
                                        int iD = (int) androidx.compose.ui.contentcapture.b.d(context3, iIntValue2);
                                        int iD2 = (int) androidx.compose.ui.contentcapture.b.d(context3, iIntValue4);
                                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context3);
                                        appCompatImageView2.setImageTintList(null);
                                        appCompatImageView2.setImageResource(iIntValue);
                                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iD, iD2);
                                        layoutParams5.setMarginEnd(i7);
                                        linearLayout3.addView(appCompatImageView2, layoutParams5);
                                    }
                                }
                            }
                        }
                        if (doTextInfoV4 != null) {
                            dlsTextView = new DlsTextView(context3, null, 2, null);
                            androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV4);
                            if (num4 == 0) {
                                i9 = 0;
                            } else {
                                if (num4.intValue() > 0) {
                                    num3 = num4;
                                } else {
                                    num3 = null;
                                }
                                if (num3 != null) {
                                    int iIntValue5 = num3.intValue();
                                    i9 = 0;
                                    dlsTextView.setIncludeFontPadding(false);
                                    dlsTextView.setMaxLines(iIntValue5);
                                    dlsTextView.setEllipsize(TextUtils.TruncateAt.END);
                                } else {
                                    i9 = 0;
                                }
                            }
                            i8 = -2;
                            linearLayout3.addView(dlsTextView, new LinearLayout.LayoutParams(i9, -2, 1.0f));
                        } else {
                            i8 = -2;
                        }
                        layoutParams = new LinearLayout.LayoutParams(-1, i8);
                        if (i17 > 0) {
                            layoutParams.topMargin = i7;
                        }
                        linearLayout2.addView(linearLayout3, layoutParams);
                    } else {
                        Context context4 = linearLayout2.getContext();
                        context4.getClass();
                        Integer numValueOf4 = i20 > 0 ? Integer.valueOf((int) androidx.compose.ui.contentcapture.b.d(context4, i20)) : i20 == -1 ? num : null;
                        if (numValueOf4 != null) {
                            int iIntValue6 = numValueOf4.intValue();
                            cVar2 = cVar;
                            Context context5 = linearLayout2.getContext();
                            context5.getClass();
                            Integer numB1 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.b0(context5, i20, dimensionPixelSize3);
                            if (numB1 != null) {
                                int iIntValue7 = numB1.intValue();
                                Context context6 = linearLayout2.getContext();
                                context6.getClass();
                                Integer numB2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.b0(context6, i18, dimensionPixelSize3);
                                int iIntValue8 = numB2 != null ? numB2.intValue() : 0;
                                Integer numB3 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.b0(context6, i20, dimensionPixelSize3);
                                int iMax = Math.max(iIntValue8, numB3 != null ? numB3.intValue() : 0);
                                FrameLayout frameLayout = new FrameLayout(linearLayout2.getContext());
                                AppCompatImageView appCompatImageView3 = new AppCompatImageView(linearLayout2.getContext());
                                appCompatImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                z = z;
                                Context context7 = linearLayout2.getContext();
                                context7.getClass();
                                DlsTextView dlsTextView3 = new DlsTextView(context7, null, 2, null);
                                androidx.compose.ui.contentcapture.b.j(dlsTextView3, doTextInfoV4);
                                frameLayout.addView(appCompatImageView3, new FrameLayout.LayoutParams(-2, iIntValue7));
                                i7 = dimensionPixelSize2;
                                f2 = f2;
                                eVar2.f45174c.a(eVar2.b.b(iIntValue6, -1, eVar2.f45173a), appCompatImageView3, new in.swiggy.android.mndutils.n(appCompatImageView3, new androidx.compose.foundation.text.selection.w(appCompatImageView3, iMax, dlsTextView3, doTextInfoV4, dimensionPixelSize2), false, 18));
                                in.swiggy.android.widget.rxcards.viewmodels.rig.o.V(iMax + i7, dlsTextView3, doTextInfoV4.f79601a);
                                frameLayout.addView(dlsTextView3, new FrameLayout.LayoutParams(-1, -2));
                                linearLayout3.addView(frameLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
                                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
                                if (i17 > 0) {
                                    layoutParams6.topMargin = i7;
                                }
                                linearLayout2.addView(linearLayout3, layoutParams6);
                            }
                        } else {
                            cVar2 = cVar;
                        }
                        i7 = dimensionPixelSize2;
                        if (eVar2 != null) {
                            if (i20 > 0) {
                                numValueOf3 = Integer.valueOf((int) androidx.compose.ui.contentcapture.b.d(context3, i20));
                            } else if (i20 == -1) {
                                numValueOf3 = num;
                            } else {
                                numValueOf3 = null;
                            }
                            if (numValueOf3 != null) {
                                iIntValue3 = numValueOf3.intValue();
                                appCompatImageView = new AppCompatImageView(context3);
                                appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                numB0 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.b0(context3, i20, dimensionPixelSize3);
                                if (numB0 != null) {
                                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, numB0.intValue());
                                    layoutParams7.setMarginEnd(i7);
                                    linearLayout3.addView(appCompatImageView, layoutParams7);
                                    eVar2.f45174c.a(eVar2.b.b(iIntValue3, -1, eVar2.f45173a), appCompatImageView, new in.swiggy.android.mndutils.n(appCompatImageView, null, false, 18));
                                }
                            }
                        } else {
                            num2 = cVar4.b;
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                                numValueOf = Integer.valueOf(i18);
                                if (i18 <= 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    iIntValue2 = numValueOf.intValue();
                                    numValueOf2 = Integer.valueOf(i20);
                                    if (i20 <= 0) {
                                        numValueOf2 = null;
                                    }
                                    if (numValueOf2 != null) {
                                        int iIntValue9 = numValueOf2.intValue();
                                        int iD3 = (int) androidx.compose.ui.contentcapture.b.d(context3, iIntValue2);
                                        int iD4 = (int) androidx.compose.ui.contentcapture.b.d(context3, iIntValue9);
                                        AppCompatImageView appCompatImageView4 = new AppCompatImageView(context3);
                                        appCompatImageView4.setImageTintList(null);
                                        appCompatImageView4.setImageResource(iIntValue);
                                        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(iD3, iD4);
                                        layoutParams8.setMarginEnd(i7);
                                        linearLayout3.addView(appCompatImageView4, layoutParams8);
                                    }
                                }
                            }
                        }
                        if (doTextInfoV4 != null) {
                            dlsTextView = new DlsTextView(context3, null, 2, null);
                            androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV4);
                            if (num4 == 0) {
                                i9 = 0;
                            } else {
                                if (num4.intValue() > 0) {
                                    num3 = num4;
                                } else {
                                    num3 = null;
                                }
                                if (num3 != null) {
                                    int iIntValue10 = num3.intValue();
                                    i9 = 0;
                                    dlsTextView.setIncludeFontPadding(false);
                                    dlsTextView.setMaxLines(iIntValue10);
                                    dlsTextView.setEllipsize(TextUtils.TruncateAt.END);
                                } else {
                                    i9 = 0;
                                }
                            }
                            i8 = -2;
                            linearLayout3.addView(dlsTextView, new LinearLayout.LayoutParams(i9, -2, 1.0f));
                        } else {
                            i8 = -2;
                        }
                        layoutParams = new LinearLayout.LayoutParams(-1, i8);
                        if (i17 > 0) {
                            layoutParams.topMargin = i7;
                        }
                        linearLayout2.addView(linearLayout3, layoutParams);
                    }
                    dimensionPixelSize2 = i7;
                    it3 = it4;
                    i15 = i16;
                    i3 = i19;
                    hVar = hVar3;
                    f2 = f2;
                    cVar = cVar2;
                    z = z;
                    hVar2 = hVar2;
                    dimension = dimension;
                }
                f2 = f2;
                z = z;
                cVar = cVar;
                hVar = hVar;
                hVar2 = hVar2;
                dimension = dimension;
                i3 = i3;
                f5 = null;
            }
            linearLayout2.setVisibility(i6);
        } else {
            f2 = f2;
            z = z;
            cVar = cVar;
            hVar = hVar;
            hVar2 = hVar2;
            dimension = dimension;
            i3 = i3;
            f5 = null;
        }
        if ((j3 & 145) != 0) {
            kotlin.jvm.internal.m.j0(this.K, f2);
        }
        if (j10 != 0) {
            kotlin.jvm.internal.m.e0(this.K, dimension);
        }
        if (j8 != 0) {
            ConstraintLayout constraintLayout = this.K;
            constraintLayout.getClass();
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.a(constraintLayout, hVar2, true);
        }
        if ((j3 & 148) != 0) {
            this.A.setFavorite(z);
        }
        if ((j3 & 152) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.n(this.A, cVar, Integer.valueOf(i3), Integer.valueOf(i5));
        }
        if ((j3 & 136) != 0) {
            CardContainer cardContainer2 = this.B;
            cardContainer2.getClass();
            in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.h hVar4 = hVar;
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.a(cardContainer2, hVar4, true);
            if (hVar4 == null || (cornerRadius = hVar4.f46920d) == null) {
                return;
            }
            float topLeft = cornerRadius.getTopLeft();
            Float fValueOf = topLeft > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(topLeft) : f5;
            if (fValueOf != null) {
                cardContainer2.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(1, cardContainer2.getResources().getDisplayMetrics().density * fValueOf.floatValue(), false));
                cardContainer2.setClipToOutline(true);
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 128L;
        }
        C();
    }
}
