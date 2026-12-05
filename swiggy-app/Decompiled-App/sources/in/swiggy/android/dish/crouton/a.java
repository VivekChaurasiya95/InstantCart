package in.swiggy.android.dish.crouton;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.dishkit.i;
import in.swiggy.android.dls.addbutton.g;
import in.swiggy.android.dls.addbutton.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43378a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f43378a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f43378a;
        i iVar = i.f43877a;
        boolean z = false;
        b bVar = this.b;
        switch (i2) {
            case 0:
                b bVar2 = this.b;
                k kVar = bVar2.f43384i;
                if (kVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                in.swiggy.android.commons.utils.a aVar = bVar2.f43385j;
                if (aVar != null) {
                    return new in.swiggy.android.dish.customisation.utils.a(kVar, ((d) aVar).a(), false, new ComboCroutonViewModel$aipSuperButtonControllerDelegate$1$1(0, bVar2, b.class, "onAddItemClicked", "onAddItemClicked()V", 0));
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 1:
                q qVar = q.f43981c;
                b bVar3 = this.b;
                a aVar2 = new a(bVar3, 8);
                a aVar3 = new a(bVar3, 7);
                ComboCroutonViewModel$addButtonDataModel$2$1 comboCroutonViewModel$addButtonDataModel$2$1 = new ComboCroutonViewModel$addButtonDataModel$2$1(0, bVar3, b.class, "goToCart", "goToCart()V", 0);
                int i3 = bVar3.f43388m.b;
                if (bVar3.f43386k != null) {
                    return new g(qVar, aVar2, aVar3, comboCroutonViewModel$addButtonDataModel$2$1, "", i3, null, null, null, null, ThemeType.DEFAULT, null, null, null, null, null, null, 260032);
                }
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            case 2:
                if (bVar.f43380e) {
                    in.swiggy.android.commons.utils.a aVar4 = bVar.f43385j;
                    if (aVar4 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (!com.bumptech.glide.d.h0(((d) aVar4).a())) {
                        z = true;
                    }
                }
                return new ObservableBoolean(z);
            case 3:
                if (bVar.f43380e) {
                    in.swiggy.android.commons.utils.a aVar5 = bVar.f43385j;
                    if (aVar5 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (com.bumptech.glide.d.h0(((d) aVar5).a())) {
                        z = true;
                    }
                }
                return new ObservableBoolean(z);
            case 4:
                return new ObservableBoolean(((ObservableBoolean) bVar.q.getF87262a()).b || ((ObservableBoolean) bVar.r.getF87262a()).b);
            case 5:
                in.swiggy.android.commons.utils.a aVar6 = bVar.f43385j;
                if (aVar6 != null) {
                    return r1.b((d) aVar6);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 6:
                return bVar.R3() ? ThemeType.AIP : ThemeType.DEFAULT;
            case 7:
                ObservableInt observableInt = bVar.f43388m;
                int i4 = observableInt.b;
                if (i4 > 1) {
                    observableInt.f(i4 - 1);
                    in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar7 = bVar.f43381f;
                    if (aVar7 != null) {
                        ((MutableLiveData) aVar7.b).setValue(new l(iVar));
                    }
                } else {
                    bVar.f43383h.run();
                }
                return Unit.f87273a;
            default:
                ObservableInt observableInt2 = bVar.f43388m;
                observableInt2.f(observableInt2.b + 1);
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar8 = bVar.f43381f;
                if (aVar8 != null) {
                    ((MutableLiveData) aVar8.b).setValue(new l(iVar));
                }
                return Unit.f87273a;
        }
    }
}
