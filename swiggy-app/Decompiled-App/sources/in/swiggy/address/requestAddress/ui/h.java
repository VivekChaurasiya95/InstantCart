package in.swiggy.address.requestAddress.ui;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.tejas.feature.listing.l;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28435a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28437d;

    public /* synthetic */ h(int i2, Object obj, Object obj2, Object obj3) {
        this.f28435a = i2;
        this.b = obj;
        this.f28436c = obj2;
        this.f28437d = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        int i2 = this.f28435a;
        Object obj = this.f28437d;
        Object obj2 = this.f28436c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                ((in.swiggy.address.requestAddress.actionHandler.a) obj2).p(((in.swiggy.address.requestAddress.data.f) obj).f28394c);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.composer.feature.addressHalfCard.data.a aVar = (in.swiggy.android.composer.feature.addressHalfCard.data.a) obj3;
                if (aVar.f37793c) {
                    ((Function0) obj).invoke();
                } else {
                    ((Function1) obj2).invoke(aVar.f37792a);
                }
                return Unit.f87273a;
            case 2:
                ((Function2) obj3).invoke(Integer.valueOf(((in.swiggy.android.composer.feature.calendar.data.a) obj2).f37836a), Integer.valueOf(((in.swiggy.android.composer.feature.calendar.data.b) obj).f37841a));
                return Unit.f87273a;
            default:
                in.swiggy.android.dinersone.viewmodel.scenes.i iVar = (in.swiggy.android.dinersone.viewmodel.scenes.i) obj3;
                in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) ((in.swiggy.android.tejas.f) obj2);
                ApiSource apiSource = (ApiSource) obj;
                ObservableBoolean observableBoolean = iVar.E2;
                hVar.getClass();
                l lVar = (l) hVar.c();
                List listF = lVar.f();
                if (listF != null) {
                    in.swiggy.android.clusterwidget.themedrop.c.l((in.swiggy.android.clusterwidget.themedrop.c) iVar.l2.getF87262a(), listF, false, 2);
                }
                ApiSource apiSource2 = ApiSource.Filters;
                if (apiSource != apiSource2 && iVar.r2) {
                    iVar.x2.clear();
                }
                observableBoolean.f(true);
                observableBoolean.b();
                if (!iVar.r2 || apiSource == apiSource2) {
                    if (apiSource == null) {
                        apiSource = ApiSource.Others;
                    }
                    iVar.y4(lVar, hVar, apiSource);
                } else if (((l) hVar.c()).l()) {
                    in.swiggy.android.doutils.factories.a aVar2 = iVar.r;
                    if (aVar2 != null) {
                        in.swiggy.android.doutils.viewmodels.a aVar3 = aVar2.f47365a;
                        aVar3.q.f("");
                        aVar3.p.f(false);
                        aVar3.f47375j.f(aVar2.a().getString(in.swiggy.android.mndutils.l.no_scenes_available_at_location));
                        aVar3.f47377l.f(aVar2.a().getString(in.swiggy.android.mndutils.l.no_scenes_serve_msg));
                        aVar3.o.f(in.swiggy.android.mndutils.i.scene_table_error);
                        aVar3.f47373h.f(in.swiggy.android.instamart_widgets.di.b.V("#201D25", 0));
                        ObservableField observableField = aVar3.f47374i;
                        in.swiggy.android.commons.utils.contextservice.c cVar = aVar2.f47366c;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        observableField.f(Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()));
                        in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.f47368e;
                        if (aVar4 == null) {
                            Intrinsics.l("eventHandler");
                            throw null;
                        }
                        in.swiggy.android.logging.error.b.e(aVar4, "do_scenes_error_alert", "do_scenes_error_not_exist_alert", "", null, null, null, 96);
                    }
                    iVar.s2.f(true);
                    iVar.t2.f(false);
                    iVar.v2.f(false);
                    in.swiggy.android.discovery.b.x(iVar.M2, false);
                    iVar.w2.f(false);
                } else {
                    if (apiSource == null) {
                        apiSource = ApiSource.Others;
                    }
                    iVar.y4(lVar, hVar, apiSource);
                }
                return Unit.f87273a;
        }
    }
}
