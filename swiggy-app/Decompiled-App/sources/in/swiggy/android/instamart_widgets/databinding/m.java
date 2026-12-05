package in.swiggy.android.instamart_widgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.mxn.GridWidgetOutline;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends z {
    public static final SparseIntArray E;
    public final androidx.compose.runtime.internal.b A;
    public final androidx.compose.runtime.internal.b B;
    public in.swiggy.android.instamart_widgets.inlinebanner.d C;
    public long D;
    public final GridWidgetOutline w;
    public final androidx.compose.runtime.internal.b x;
    public final LinearLayout y;
    public final SwiggyCommonRecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.sponsored_header, 1);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.header_strip, 2);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.section_header, 4);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.content_container, 6);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.header_barrier, 7);
    }

    public m(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 8, null, E);
        GridWidgetOutline gridWidgetOutline = (GridWidgetOutline) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[5];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(1, view, gVar);
        this.w = gridWidgetOutline;
        this.x = bVar;
        this.y = linearLayout;
        this.z = swiggyCommonRecyclerView;
        this.A = bVar2;
        this.B = bVar3;
        this.D = -1L;
        gridWidgetOutline.setTag(null);
        bVar.f6555e = this;
        linearLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        bVar2.f6555e = this;
        bVar3.f6555e = this;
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.instamart_widgets.inlinebanner.d) obj;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        long j4;
        in.swiggy.android.commonsui.rv.d dVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        float bottomLeft;
        float topRight;
        float topLeft;
        float f2;
        in.swiggy.android.mxn.f fVar;
        int i7;
        int i8;
        float f3;
        boolean z3;
        int i9;
        HashMap map;
        ArrayList arrayList;
        androidx.recyclerview.widget.u uVar;
        boolean z4;
        boolean z5;
        boolean z6;
        int i10;
        Object failure;
        boolean z7;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        androidx.recyclerview.widget.u uVar2;
        in.swiggy.android.instamart_widgets.inlinebanner.usecase.e eVar;
        HashMap map2;
        in.swiggy.android.instamart_widgets_kit.usecase.a aVar;
        ArrayList arrayList2;
        in.swiggy.android.instamart_widgets.inlinebanner.usecase.c cVarS3;
        in.swiggy.android.mxn.f fVar2;
        int iIntValue;
        in.swiggy.android.commonsui.rv.d dVar2;
        in.swiggy.android.mxn.grid.nativemxn.c cVar;
        int iIntValue2;
        CornerRadius cornerRadius;
        in.swiggy.android.instamart_widgets.inlinebanner.usecase.f fVar3;
        in.swiggy.android.instamart_widgets.inlinebanner.b bVarM;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.instamart_widgets.inlinebanner.d dVar3 = this.C;
        long j5 = 7;
        long j6 = 6;
        if ((j2 & 7) != 0) {
            ObservableInt observableInt = dVar3 != null ? dVar3.A : null;
            R(0, observableInt);
            int i17 = observableInt != null ? observableInt.b : 0;
            long j7 = j2 & 6;
            if (j7 != 0) {
                j3 = 0;
                if (dVar3 != null) {
                    uVar2 = new androidx.recyclerview.widget.u(dVar3, 18);
                    eVar = (in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) dVar3.G.getF87262a();
                    map2 = (HashMap) dVar3.p0.getF87262a();
                    z7 = dVar3.C;
                    aVar = (in.swiggy.android.instamart_widgets_kit.usecase.a) dVar3.A0.getF87262a();
                    zBooleanValue = ((Boolean) dVar3.J.getF87262a()).booleanValue();
                    zBooleanValue2 = ((Boolean) dVar3.D.getF87262a()).booleanValue();
                    arrayList2 = dVar3.Z;
                    cVarS3 = dVar3.S3();
                } else {
                    z7 = false;
                    zBooleanValue = false;
                    zBooleanValue2 = false;
                    uVar2 = null;
                    eVar = null;
                    map2 = null;
                    aVar = null;
                    arrayList2 = null;
                    cVarS3 = null;
                }
                if (j7 != 0) {
                    j2 |= zBooleanValue2 ? 16L : 8L;
                }
                if (eVar != null) {
                    iIntValue2 = ((Number) eVar.f54665i.getF87262a()).intValue();
                    cVar = (in.swiggy.android.mxn.grid.nativemxn.c) eVar.f54662f.getF87262a();
                    z = true;
                    dVar2 = (in.swiggy.android.commonsui.rv.d) eVar.f54666j.getF87262a();
                    fVar2 = (in.swiggy.android.mxn.f) eVar.f54663g.getF87262a();
                    iIntValue = ((Number) eVar.f54664h.getF87262a()).intValue();
                } else {
                    z = true;
                    fVar2 = null;
                    iIntValue = 0;
                    dVar2 = null;
                    cVar = null;
                    iIntValue2 = 0;
                }
                boolean z8 = !z7;
                in.swiggy.android.mxn.f fVar4 = fVar2;
                float dimension = this.y.getResources().getDimension(zBooleanValue2 ? in.swiggy.android.commonsui.ui.g.dimen_1dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
                boolean z9 = aVar != null ? aVar.f55051a : false;
                if (cVarS3 != null) {
                    in.swiggy.android.instamart_widgets.inlinebanner.usecase.f fVarQ = cVarS3.q();
                    CornerRadius cornerRadiusO = cVarS3.o();
                    bVarM = cVarS3.m();
                    fVar3 = fVarQ;
                    cornerRadius = cornerRadiusO;
                } else {
                    cornerRadius = null;
                    fVar3 = null;
                    bVarM = null;
                }
                if (cVar != null) {
                    int i18 = cVar.f59443h;
                    i14 = cVar.f59442g;
                    i15 = cVar.f59438c;
                    i16 = cVar.f59439d;
                    int i19 = cVar.f59440e;
                    int i20 = cVar.b;
                    i12 = i19;
                    i11 = i18;
                    i13 = i20;
                } else {
                    i11 = 0;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                }
                boolean z10 = fVar3 != null ? z : false;
                boolean z11 = bVarM != null ? z : false;
                if (cornerRadius != null) {
                    float bottomRight = cornerRadius.getBottomRight();
                    boolean z12 = z11;
                    z3 = z8;
                    z2 = z12;
                    uVar = uVar2;
                    z4 = z9;
                    z5 = zBooleanValue;
                    z6 = z10;
                    topRight = cornerRadius.getTopRight();
                    i10 = i17;
                    i4 = i14;
                    bottomLeft = cornerRadius.getBottomLeft();
                    i9 = iIntValue2;
                    f3 = bottomRight;
                    i8 = i15;
                    j4 = j2;
                    i3 = i12;
                    i2 = i16;
                    i7 = iIntValue;
                    i5 = i11;
                    dVar = dVar2;
                    topLeft = cornerRadius.getTopLeft();
                    f2 = dimension;
                    arrayList = arrayList2;
                    fVar = fVar4;
                    map = map2;
                    i6 = i13;
                } else {
                    boolean z13 = z11;
                    z3 = z8;
                    z2 = z13;
                    uVar = uVar2;
                    z4 = z9;
                    z5 = zBooleanValue;
                    z6 = z10;
                    i10 = i17;
                    f2 = dimension;
                    i4 = i14;
                    bottomLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    topRight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    j4 = j2;
                    arrayList = arrayList2;
                    i3 = i12;
                    i9 = iIntValue2;
                    fVar = fVar4;
                    i8 = i15;
                    i2 = i16;
                    i7 = iIntValue;
                    map = map2;
                    i6 = i13;
                    i5 = i11;
                    dVar = dVar2;
                    topLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            } else {
                j3 = 0;
                j5 = 7;
                j6 = 6;
                z = true;
                j4 = j2;
                i10 = i17;
                dVar = null;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                z2 = false;
                bottomLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                topRight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                topLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                fVar = null;
                i7 = 0;
                i8 = 0;
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z3 = false;
                i9 = 0;
                map = null;
                arrayList = null;
                uVar = null;
                z4 = false;
                z5 = false;
                z6 = false;
            }
        } else {
            j3 = 0;
            j5 = 7;
            j6 = 6;
            z = true;
            j4 = j2;
            dVar = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z2 = false;
            bottomLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            topRight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            topLeft = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            fVar = null;
            i7 = 0;
            i8 = 0;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z3 = false;
            i9 = 0;
            map = null;
            arrayList = null;
            uVar = null;
            z4 = false;
            z5 = false;
            z6 = false;
            i10 = 0;
        }
        if ((j4 & j6) != j3) {
            float f4 = bottomLeft;
            this.w.setDataModel(fVar);
            this.w.setBackgroundColor(i7);
            kotlin.jvm.internal.m.i0(this.w, i6);
            kotlin.jvm.internal.m.j0(this.w, i8);
            kotlin.jvm.internal.m.f0(this.w, i2);
            kotlin.jvm.internal.m.e0(this.w, i3);
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z2);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(225, dVar3);
            }
            kotlin.jvm.internal.m.g0(this.y, f2);
            kotlin.jvm.internal.m.h0(this.y, f2);
            kotlin.jvm.internal.m.e0(this.y, f2);
            androidx.compose.foundation.text.contextmenu.internal.z.N(this.y, f3, f4, topRight, topLeft, i9);
            in.swiggy.android.network.interceptors.v.F(this.z, i4);
            in.swiggy.android.network.interceptors.v.A(this.z, i5);
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.z;
            if (z3) {
                swiggyCommonRecyclerView.setOverScrollMode(z ? 1 : 0);
            } else {
                swiggyCommonRecyclerView.setOverScrollMode(2);
            }
            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = this.z;
            swiggyCommonRecyclerView2.getClass();
            if (dVar != null && !in.swiggy.android.foodcartcommons.services.c.D(swiggyCommonRecyclerView2, dVar)) {
                in.swiggy.android.imPdp.views.g gVar = new in.swiggy.android.imPdp.views.g(4, swiggyCommonRecyclerView2, dVar);
                if (swiggyCommonRecyclerView2.Y()) {
                    swiggyCommonRecyclerView2.post(gVar);
                } else {
                    try {
                        kotlin.k kVar = Result.b;
                        gVar.run();
                        failure = Unit.f87273a;
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (Result.a(failure) != null) {
                        swiggyCommonRecyclerView2.post(gVar);
                    }
                }
            }
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, arrayList);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, false, false, null, null, 0, 0, BusinessLine.Instamart, false, null);
            in.swiggy.android.mvvm.bindingadapters.b.E0(this.z, uVar, Boolean.valueOf(z4));
            if (!this.A.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z5);
            }
            if (this.A.m()) {
                ((z) this.A.b).N(225, dVar3);
            }
            if (!this.B.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z6);
            }
            if (this.B.m()) {
                ((z) this.B.b).N(225, dVar3);
            }
        }
        if ((j4 & j5) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.z, i10);
        }
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.A.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        z zVar3 = (z) this.B.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 4L;
        }
        C();
    }
}
