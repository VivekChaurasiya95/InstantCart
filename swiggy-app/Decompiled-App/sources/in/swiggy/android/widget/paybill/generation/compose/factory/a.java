package in.swiggy.android.widget.paybill.generation.compose.factory;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f76097a;

    public a(d0 d0Var) {
        d0Var.getClass();
        this.f76097a = d0Var;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(GenerateBillWidgetEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        GenerateBillWidgetEntity generateBillWidgetEntity = listingCardEntity instanceof GenerateBillWidgetEntity ? (GenerateBillWidgetEntity) listingCardEntity : null;
        if (generateBillWidgetEntity == null) {
            return null;
        }
        d0 d0Var = this.f76097a;
        boolean zI = d0Var.i();
        in.swiggy.android.widget.paybill.generation.compose.h hVar2 = new in.swiggy.android.widget.paybill.generation.compose.h(generateBillWidgetEntity, zI, zI && d0Var.h());
        return new h0(hVar2.f76098a, new BillGenerationComposeWidgetFactory$toItemSlots$1(1, hVar2, in.swiggy.android.widget.paybill.generation.compose.h.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new BillGenerationComposeWidgetFactory$toItemSlots$2(0, hVar2, in.swiggy.android.widget.paybill.generation.compose.h.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
