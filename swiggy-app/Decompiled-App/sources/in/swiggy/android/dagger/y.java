package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.activities.SettingsUpdateActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.feature.datasharing.DataShareActivity;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.receiver.AppUpdateBroadcastReceiver;
import in.swiggy.android.services.ChatBubbleService;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40583a;
    public final w1 b;

    public /* synthetic */ y(w1 w1Var, int i2) {
        this.f40583a = i2;
        this.b = w1Var;
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40583a;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((AppUpdateBroadcastReceiver) obj).f62431a = (SharedPreferences) w1Var.f40459d.get();
                break;
            case 1:
                ChatBubbleService chatBubbleService = (ChatBubbleService) obj;
                chatBubbleService.w = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                chatBubbleService.x = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                break;
            case 2:
                ChatNotificationReplyReceiver chatNotificationReplyReceiver = (ChatNotificationReplyReceiver) obj;
                chatNotificationReplyReceiver.f60324a = (in.swiggy.android.notificationkit.chatnotification.utils.a) w1Var.C6.get();
                chatNotificationReplyReceiver.b = (IFeatureFlags) w1Var.f40463h.get();
                break;
            case 3:
                ((DataShareActivity) obj).f48280i = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                break;
            case 4:
                FileStorageListingActivity fileStorageListingActivity = (FileStorageListingActivity) obj;
                fileStorageListingActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                fileStorageListingActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                fileStorageListingActivity.n = dagger.internal.b.a(w1Var.N);
                fileStorageListingActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                fileStorageListingActivity.p = (SharedPreferences) w1Var.f40459d.get();
                fileStorageListingActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                fileStorageListingActivity.r = w1Var.M0();
                fileStorageListingActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                fileStorageListingActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                fileStorageListingActivity.u = dagger.internal.b.a(w1Var.t);
                fileStorageListingActivity.v = (dagger.b) w1Var.x7.f27364a;
                fileStorageListingActivity.A = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                fileStorageListingActivity.B = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                break;
            case 5:
                FiltersActivityV3 filtersActivityV3 = (FiltersActivityV3) obj;
                filtersActivityV3.f27359i = (dagger.android.c) w1Var.o5.get();
                filtersActivityV3.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                filtersActivityV3.n = dagger.internal.b.a(w1Var.N);
                filtersActivityV3.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                filtersActivityV3.p = (SharedPreferences) w1Var.f40459d.get();
                filtersActivityV3.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                filtersActivityV3.r = w1Var.M0();
                filtersActivityV3.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                filtersActivityV3.t = (IFeatureFlags) w1Var.f40463h.get();
                filtersActivityV3.u = dagger.internal.b.a(w1Var.t);
                filtersActivityV3.v = (dagger.b) w1Var.x7.f27364a;
                filtersActivityV3.C = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                break;
            case 6:
                FtuePopupDialog ftuePopupDialog = (FtuePopupDialog) obj;
                ftuePopupDialog.x1 = (dagger.android.c) w1Var.o5.get();
                ftuePopupDialog.A1 = w1Var.p5;
                ftuePopupDialog.Z1 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                ftuePopupDialog.a2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                break;
            case 7:
                ((MenuSharedReceiver) obj).f56534a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                break;
            case 8:
                RatingActivity ratingActivity = (RatingActivity) obj;
                ratingActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                ratingActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                ratingActivity.n = dagger.internal.b.a(w1Var.N);
                ratingActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                ratingActivity.p = (SharedPreferences) w1Var.f40459d.get();
                ratingActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                ratingActivity.r = w1Var.M0();
                ratingActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                ratingActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                ratingActivity.u = dagger.internal.b.a(w1Var.t);
                ratingActivity.v = (dagger.b) w1Var.x7.f27364a;
                ratingActivity.C = (SharedPreferences) w1Var.f40459d.get();
                break;
            case 9:
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = (SeoDeeplinkCoordinatorActivity) obj;
                seoDeeplinkCoordinatorActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                seoDeeplinkCoordinatorActivity.f41435k = Optional.of(w1Var.I0());
                break;
            case 10:
                SettingsUpdateActivity settingsUpdateActivity = (SettingsUpdateActivity) obj;
                settingsUpdateActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                settingsUpdateActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                settingsUpdateActivity.n = dagger.internal.b.a(w1Var.N);
                settingsUpdateActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                settingsUpdateActivity.p = (SharedPreferences) w1Var.f40459d.get();
                settingsUpdateActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                settingsUpdateActivity.r = w1Var.M0();
                settingsUpdateActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                settingsUpdateActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                settingsUpdateActivity.u = dagger.internal.b.a(w1Var.t);
                settingsUpdateActivity.v = (dagger.b) w1Var.x7.f27364a;
                settingsUpdateActivity.A = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                settingsUpdateActivity.B = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                break;
            case 11:
                ThemeDropPopupDialog themeDropPopupDialog = (ThemeDropPopupDialog) obj;
                themeDropPopupDialog.x1 = (dagger.android.c) w1Var.o5.get();
                themeDropPopupDialog.A1 = w1Var.s5;
                themeDropPopupDialog.a2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                themeDropPopupDialog.b2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                themeDropPopupDialog.c2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                break;
            default:
                WebviewActivity webviewActivity = (WebviewActivity) obj;
                webviewActivity.f27359i = (dagger.android.c) w1Var.o5.get();
                webviewActivity.f30495m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                webviewActivity.n = dagger.internal.b.a(w1Var.N);
                webviewActivity.o = dagger.internal.b.a(w1Var.o);
                dagger.internal.b.a(w1Var.Q);
                webviewActivity.p = (SharedPreferences) w1Var.f40459d.get();
                webviewActivity.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                webviewActivity.r = w1Var.M0();
                webviewActivity.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
                webviewActivity.t = (IFeatureFlags) w1Var.f40463h.get();
                webviewActivity.u = dagger.internal.b.a(w1Var.t);
                webviewActivity.v = (dagger.b) w1Var.x7.f27364a;
                webviewActivity.A = (in.swiggy.android.repositories.nps.repository.a) w1Var.C0.get();
                break;
        }
    }
}
