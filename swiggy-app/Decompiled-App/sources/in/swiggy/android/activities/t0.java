package in.swiggy.android.activities;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.mvvm.viewmodels.settings.GTMEventsType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29873a;
    public final /* synthetic */ SettingsActivity b;

    public /* synthetic */ t0(SettingsActivity settingsActivity, int i2) {
        this.f29873a = i2;
        this.b = settingsActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29873a;
        SettingsActivity settingsActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = SettingsActivity.G;
                settingsActivity.finish();
                break;
            case 1:
                in.swiggy.android.mvvm.viewmodels.settings.d dVar = settingsActivity.A;
                if (dVar != null) {
                    in.swiggy.android.mvvm.services.l lVar = dVar.D;
                    in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
                    AppCompatActivity appCompatActivityA0 = mVar.a0();
                    in.swiggy.android.apputils.e eVar = lVar.f57946e;
                    if (eVar == null || appCompatActivityA0 == null) {
                        int i4 = CollectionActivity.M;
                        Context context = mVar.getF30397e();
                        context.getClass();
                        Intent intent = new Intent(context, (Class<?>) CollectionActivity.class);
                        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, context);
                        intent.putExtra("fetch_hidden", true);
                        context.startActivity(intent);
                    } else {
                        eVar.a(appCompatActivityA0, "swiggy://dislike");
                    }
                }
                break;
            case 2:
                in.swiggy.android.mvvm.viewmodels.settings.d dVar2 = settingsActivity.A;
                if (dVar2 != null) {
                    dVar2.x4(null, false, false);
                }
                break;
            case 3:
                in.swiggy.android.mvvm.viewmodels.settings.d dVar3 = settingsActivity.A;
                if (dVar3 != null) {
                    dVar3.w4("", GTMEventsType.IMPRESSION_RECONFIRMATION_POPUP);
                }
                break;
            case 4:
                in.swiggy.android.mvvm.viewmodels.settings.d dVar4 = settingsActivity.A;
                if (dVar4 != null) {
                    dVar4.x4(null, false, false);
                }
                break;
            case 5:
                in.swiggy.android.mvvm.viewmodels.settings.d dVar5 = settingsActivity.A;
                if (dVar5 != null) {
                    dVar5.p4();
                }
                break;
            case 6:
                in.swiggy.android.mvvm.viewmodels.settings.d dVar6 = settingsActivity.A;
                if (dVar6 != null) {
                    dVar6.w4("", GTMEventsType.IMPRESSION_EVENTS_FOR_ACCOUNT_DELETION);
                }
                break;
            default:
                in.swiggy.android.mvvm.viewmodels.settings.d dVar7 = settingsActivity.A;
                if (dVar7 != null) {
                    dVar7.w4("", GTMEventsType.DELETE_ACCOUNT_BUTTON_CLICKED);
                    dVar7.x4(null, false, true);
                }
                break;
        }
        return Unit.f87273a;
    }
}
