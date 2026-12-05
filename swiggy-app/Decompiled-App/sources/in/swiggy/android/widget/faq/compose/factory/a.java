package in.swiggy.android.widget.faq.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.faq.compose.b;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71425a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f71426c;

    public a(b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, String str) {
        str.getClass();
        aVar.getClass();
        b2Var.getClass();
        this.f71425a = str;
        this.b = aVar;
        this.f71426c = b2Var;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.faq.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.listing.faq.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.faq.model.a ? (in.swiggy.android.tejas.feature.listing.faq.model.a) listingCardEntity : null;
        if (aVar == null) {
            return null;
        }
        return e(aVar, hVar, this.f71426c, new defpackage.h(23));
    }

    public final h0 e(in.swiggy.android.tejas.feature.listing.faq.model.a aVar, h hVar, b2 b2Var, Function0 function0) {
        b2Var.getClass();
        int i2 = hVar.f69877a;
        String str = hVar.f69878c;
        if (StringsKt.T(str)) {
            str = this.f71425a;
        }
        b bVar = new b(aVar, i2, str, this.b, b2Var, function0);
        return new h0(bVar.f71420k, new FaqComposeWidgetFactory$createItemSlot$2(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new FaqComposeWidgetFactory$createItemSlot$3(0, bVar, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
