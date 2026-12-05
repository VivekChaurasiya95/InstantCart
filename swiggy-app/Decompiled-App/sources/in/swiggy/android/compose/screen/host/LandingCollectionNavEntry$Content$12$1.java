package in.swiggy.android.compose.screen.host;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.collection.CollectionExitCaptiveDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionNavEntry$Content$12$1", f = "LandingCollectionNavEntry.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionNavEntry$Content$12$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34007a;
    public final /* synthetic */ l6 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j1 f34008c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionNavEntry$Content$12$1(androidx.compose.runtime.y2 y2Var, l6 l6Var, j1 j1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34007a = y2Var;
        this.b = l6Var;
        this.f34008c = j1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionNavEntry$Content$12$1(this.f34007a, this.b, this.f34008c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionNavEntry$Content$12$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.partialcart.u uVar = (in.swiggy.android.partialcart.u) this.f34007a.getValue();
        if (uVar != null) {
            in.swiggy.android.dagger.b7 b7Var = this.b.s;
            j1 j1Var = this.f34008c;
            LandingCollectionNavEntry$Content$12$1$1$1 landingCollectionNavEntry$Content$12$1$1$1 = new LandingCollectionNavEntry$Content$12$1$1$1(0, j1Var, j1.class, "onCollectionExitDialogStay", "onCollectionExitDialogStay()V", 0);
            LandingCollectionNavEntry$Content$12$1$1$2 landingCollectionNavEntry$Content$12$1$1$2 = new LandingCollectionNavEntry$Content$12$1$1$2(0, j1Var, j1.class, "onCollectionExitDialogGoBack", "onCollectionExitDialogGoBack()V", 0);
            LandingCollectionNavEntry$Content$12$1$1$3 landingCollectionNavEntry$Content$12$1$1$3 = new LandingCollectionNavEntry$Content$12$1$1$3(0, j1Var, j1.class, "onCollectionExitDialogCancelled", "onCollectionExitDialogCancelled()V", 0);
            AppCompatActivity appCompatActivity = b7Var.f39370a;
            in.swiggy.android.dagger.j9 j9Var = b7Var.b;
            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity) && appCompatActivity.getSupportFragmentManager().findFragmentByTag("collection_exit_dialog") == null) {
                CollectionExitCaptiveDialog collectionExitCaptiveDialog = new CollectionExitCaptiveDialog();
                Bundle bundle = new Bundle();
                bundle.putInt("mode", 1);
                bundle.putString("dialogTitleString", uVar.f61712a);
                bundle.putInt("dialogMessageRid", -1);
                bundle.putString("dialogMessageString", uVar.b);
                bundle.putString("positiveTextString", appCompatActivity.getString(in.swiggy.android.commonapp.m.collection_exit_dialog_stay));
                bundle.putString("negativeTextString", appCompatActivity.getString(in.swiggy.android.commonapp.m.collection_exit_dialog_go_back));
                bundle.putString("neutralTextString", null);
                bundle.putBoolean("hideNegativeButton", false);
                bundle.putBoolean("hidePositiveButton", false);
                bundle.putBoolean("showFullWidthPositiveButton", false);
                bundle.putBoolean("showFullWidthNegativeButton", false);
                bundle.putBoolean("closeButtonVisibility", true);
                bundle.putBoolean("disableBackPress", true);
                bundle.putSerializable("themeType", ThemeType.DEFAULT);
                bundle.putBoolean("verticalButtonEnabled", false);
                collectionExitCaptiveDialog.setArguments(bundle);
                String str = uVar.f61713c;
                if (str.length() == 0) {
                    str = "https://media-assets.swiggy.com/AIP/LeaveCart.png";
                }
                int i2 = (int) (80.0f * appCompatActivity.getResources().getDisplayMetrics().density);
                collectionExitCaptiveDialog.z1(i2, i2, str);
                Bundle arguments = collectionExitCaptiveDialog.getArguments();
                if (arguments != null) {
                    arguments.putBoolean("headerCentered", true);
                }
                Bundle arguments2 = collectionExitCaptiveDialog.getArguments();
                if (arguments2 != null) {
                    arguments2.putInt("textGravity", 17);
                }
                Bundle arguments3 = collectionExitCaptiveDialog.getArguments();
                if (arguments3 != null) {
                    arguments3.putBoolean("titleCentered", true);
                }
                int i3 = in.swiggy.android.commonsui.ui.f.paleGreyThree;
                Bundle arguments4 = collectionExitCaptiveDialog.getArguments();
                if (arguments4 != null) {
                    arguments4.putInt("closeIconBGTint", i3);
                }
                Bundle arguments5 = collectionExitCaptiveDialog.getArguments();
                if (arguments5 != null) {
                    arguments5.putInt("titleLineHeight", 25);
                }
                Bundle arguments6 = collectionExitCaptiveDialog.getArguments();
                if (arguments6 != null) {
                    arguments6.putInt("subtitleMarginTop", 7);
                }
                Bundle arguments7 = collectionExitCaptiveDialog.getArguments();
                if (arguments7 != null) {
                    arguments7.putInt("buttonMarginTop", 28);
                }
                collectionExitCaptiveDialog.Q = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(landingCollectionNavEntry$Content$12$1$1$1, landingCollectionNavEntry$Content$12$1$1$2, false, 18);
                collectionExitCaptiveDialog.S = landingCollectionNavEntry$Content$12$1$1$3;
                collectionExitCaptiveDialog.V = j9Var;
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                in.swiggy.android.dodineoutwidgets.di.a.M(collectionExitCaptiveDialog, supportFragmentManager, "collection_exit_dialog", true);
            }
        }
        return Unit.f87273a;
    }
}
