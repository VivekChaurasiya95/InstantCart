package in.swiggy.android.widget.instamart.item.kit.helpers;

import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74399a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f74399a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f74399a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                i iVar = (i) obj2;
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    iVar.a((in.swiggy.android.tejas.im.userPrefrence.b) ((in.swiggy.android.tejas.h) fVar).c());
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    if (gVar.d() instanceof in.swiggy.android.tejas.im.userPrefrence.b) {
                        Object objD = gVar.d();
                        objD.getClass();
                        iVar.f74413m = false;
                        iVar.a((in.swiggy.android.tejas.im.userPrefrence.b) objD);
                    }
                }
                return Unit.f87273a;
            case 1:
                i iVar2 = (i) obj2;
                ObservableField observableField = iVar2.b;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                HashMap map = iVar2.n;
                k kVar = iVar2.f74404d;
                if (zBooleanValue && Intrinsics.e(kVar.f74422i, observableField.e())) {
                    Object objE = observableField.e();
                    InstamartProduct instamartProduct = iVar2.f74411k;
                    String productId = instamartProduct != null ? instamartProduct.getProductId() : null;
                    g gVar2 = new g(iVar2);
                    if (objE != null && productId != null) {
                        gVar2.invoke(objE, productId);
                    }
                    kVar.f74422i = "0";
                } else if (!zBooleanValue) {
                    kVar.f74419f.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.im.userPrefrence.b("0", "0", false), null, 6));
                    a aVar = iVar2.f74409i;
                    if (aVar != null) {
                        aVar.a(false);
                    }
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        map.put((String) ((Map.Entry) it.next()).getKey(), Boolean.FALSE);
                    }
                    iVar2.f74402a.f(false);
                }
                return Unit.f87273a;
            case 2:
                ((i) obj2).f74403c.f(null);
                return Unit.f87273a;
            default:
                k kVar2 = (k) obj2;
                in.swiggy.android.tejas.im.userPrefrence.b bVar = (in.swiggy.android.tejas.im.userPrefrence.b) obj;
                bVar.getClass();
                n.w(kVar2.f74418e, null, null, new InstamartFavoriteService$favApi$1$1(kVar2, bVar, null), 3);
                return Unit.f87273a;
        }
    }
}
