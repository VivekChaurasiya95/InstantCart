package in.swiggy.android.instamart_widgets.featuredproducts;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.bindingadapters.x;
import in.swiggy.android.mxn.grid.nativemxn.u;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f54556d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f54557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, BusinessLine businessLine, in.swiggy.android.commonsui.lifecycle.a aVar, boolean z) {
        super(businessLine, z, aVar);
        this.f54557e = lVar;
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.h
    public boolean a() {
        switch (this.f54556d) {
            case 2:
                return ((u) this.f54557e).X3;
            default:
                return super.a();
        }
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.x
    public final void c(int i2) {
        int i3 = this.f54556d;
        Object obj = this.f54557e;
        switch (i3) {
            case 0:
                Object objW = CollectionsKt.W(i2, ((l) obj).J);
                in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar = objW instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) objW : null;
                if (aVar != null) {
                    aVar.q();
                }
                break;
            case 1:
                in.swiggy.android.mxn.feature.stackedwidget.g.R3((in.swiggy.android.mxn.feature.stackedwidget.g) obj, i2);
                break;
            default:
                ((u) obj).x1(i2, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(in.swiggy.android.mxn.feature.stackedwidget.g gVar, BusinessLine businessLine, boolean z, in.swiggy.android.commonsui.lifecycle.a aVar) {
        super(businessLine, z, aVar);
        this.f54557e = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(BusinessLine businessLine, u uVar, boolean z, in.swiggy.android.commonsui.lifecycle.a aVar) {
        super(businessLine, z, aVar);
        this.f54557e = uVar;
    }
}
