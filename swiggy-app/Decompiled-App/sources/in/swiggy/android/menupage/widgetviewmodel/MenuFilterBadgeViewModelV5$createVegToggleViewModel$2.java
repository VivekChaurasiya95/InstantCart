package in.swiggy.android.menupage.widgetviewmodel;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterVegClassifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFilterBadgeViewModelV5$createVegToggleViewModel$2 extends FunctionReferenceImpl implements Function1<MenuFilterVegClassifier, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MenuFilterVegClassifier menuFilterVegClassifier = (MenuFilterVegClassifier) obj;
        menuFilterVegClassifier.getClass();
        k kVar = (k) this.receiver;
        ArrayList arrayList = kVar.M;
        Pair pair = menuFilterVegClassifier == MenuFilterVegClassifier.VEG ? new Pair(MenuItem.EGG, MenuItem.VEG) : new Pair(MenuItem.VEG, MenuItem.EGG);
        String str = (String) pair.f87263a;
        String str2 = (String) pair.b;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (Intrinsics.e(((in.swiggy.android.tejas.feature.menu.filter.model.a) it.next()).d(), str)) {
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            in.swiggy.android.tejas.feature.menu.filter.model.a aVarA = in.swiggy.android.tejas.feature.menu.filter.model.a.a((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue), true, str2, 443);
            arrayList.set(iIntValue, aVarA);
            kVar.V3(aVarA);
            kVar.m4(false);
        }
        return Unit.f87273a;
    }
}
