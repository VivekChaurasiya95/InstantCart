package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72492a;
    public final /* synthetic */ i b;

    public /* synthetic */ a(i iVar, int i2) {
        this.f72492a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.f72492a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                return iVar.C();
            case 1:
                in.swiggy.android.widget.compose.kit.h hVar = iVar.f72525d.f69942a.f69926a;
                hVar.getClass();
                boolean z2 = hVar.w;
                Map map = hVar.f69880e;
                if (z2) {
                    z = false;
                } else {
                    if (!map.containsKey(kotlin.jvm.internal.q.a(CrossSellItemsEntity.class))) {
                        Collection collectionValues = map.values();
                        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                            Iterator it = collectionValues.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str = (String) it.next();
                                    if (Intrinsics.e(str, "VARIANT_SPLIT_CARD_ITEM") || Intrinsics.e(str, "VARIANT_INSTAMART_SEARCH")) {
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                return iVar.f72530i.getItemId();
            default:
                return iVar.f72523a.getAnalyticsData();
        }
    }
}
