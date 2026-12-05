package in.swiggy.android.customisationsheets.sheets.ui;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.searchlanding.recents.RecentsHeaderViewModel$HeaderType;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39221a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f39221a = i2;
        this.b = obj;
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        AppCompatActivity appCompatActivity;
        int i2 = this.f39221a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.dochatbot.databinding.b bVar = ((IndividualItemsBottomSheet) obj).c2;
                if (bVar != null) {
                    bVar.t();
                }
                break;
            case 1:
                ((in.swiggy.android.feature.userConsent.viewModel.c) obj).T3();
                break;
            case 2:
                in.swiggy.android.feature.web.viewmodel.c cVar = (in.swiggy.android.feature.web.viewmodel.c) obj;
                cVar.g1.f(false);
                ((m) ((in.swiggy.android.feature.web.service.e) cVar.D).f12629a).l1();
                break;
            case 3:
                ((e0) obj).run();
                break;
            case 4:
                in.swiggy.android.giftingCart.d dVar = (in.swiggy.android.giftingCart.d) obj;
                String strC = dVar.f51644e.c();
                if (strC != null) {
                    in.swiggy.android.discovery.gifting.b bVar2 = dVar.f51645f;
                    bVar2.getClass();
                    if ((StringsKt.K(strC, "http", false) || StringsKt.K(strC, "swiggy://", false) || StringsKt.K(strC, "swiggydiners://", false) || StringsKt.K(strC, "swiggyirctc://", false) || StringsKt.K(strC, "toing://", false)) && (appCompatActivity = (AppCompatActivity) bVar2.f41969c.get()) != null) {
                        Intent intent = new Intent(appCompatActivity, (Class<?>) HomeActivity.class);
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(strC));
                        intent.putExtra("screen_name", bVar2.b.R());
                        intent.addFlags(603979776);
                        bVar2.f41968a.a(intent, appCompatActivity, true);
                    }
                }
                break;
            default:
                in.swiggy.android.searchlanding.recents.c cVar2 = (in.swiggy.android.searchlanding.recents.c) obj;
                RecentsHeaderViewModel$HeaderType recentsHeaderViewModel$HeaderType = cVar2.f63739g;
                in.swiggy.android.analytics.interfaces.a aVar = cVar2.f63735c;
                if (recentsHeaderViewModel$HeaderType != RecentsHeaderViewModel$HeaderType.EMPTY) {
                    cVar2.f63734a.invoke(recentsHeaderViewModel$HeaderType);
                    aVar.d(aVar.t("explore", cVar2.f63739g == RecentsHeaderViewModel$HeaderType.SHOW_MORE ? "click-see-all" : "click-see-less", "-", 9999));
                }
                break;
        }
    }
}
