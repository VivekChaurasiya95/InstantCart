package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ISuperPlanHalfCardLinkResolver;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SuperPlanHalfCardLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISuperPlanHalfCardLinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "superPlanHalfCardLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ISuperPlanHalfCardLinkResolver;)V", "renderTarget", "", "childIntent", "Landroid/content/Intent;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", Labels.HyperSdk.PROCESS, "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuperPlanHalfCardLinkProcessor extends BaseLinkProcessor<ISuperPlanHalfCardLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuperPlanHalfCardLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ISuperPlanHalfCardLinkResolver iSuperPlanHalfCardLinkResolver) {
        super(swiggyApplication, iSuperPlanHalfCardLinkResolver);
        swiggyApplication.getClass();
        iSuperPlanHalfCardLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        return new Intent();
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        in.swiggy.android.feature.landing.viewmodel.z zVarB5;
        childIntent.getClass();
        activity.getClass();
        if (activity instanceof LandingCollectionListingActivity) {
            Fragment fragmentFindFragmentByTag = ((LandingCollectionListingActivity) activity).getSupportFragmentManager().findFragmentByTag("LandingCollectionFragment");
            LandingCollectionFragment landingCollectionFragment = fragmentFindFragmentByTag instanceof LandingCollectionFragment ? (LandingCollectionFragment) fragmentFindFragmentByTag : null;
            if (landingCollectionFragment != null) {
                in.swiggy.android.feature.landing.viewmodel.u uVar = (in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment.u1();
                zVarB5 = uVar != null ? uVar.b5() : null;
                if (zVarB5 != null) {
                    zVarB5.a();
                    return;
                }
                return;
            }
            return;
        }
        if (activity instanceof CollectionActivity) {
            Fragment fragmentFindFragmentByTag2 = ((CollectionActivity) activity).getSupportFragmentManager().findFragmentByTag("CollectionFragment");
            CollectionFragment collectionFragment = fragmentFindFragmentByTag2 instanceof CollectionFragment ? (CollectionFragment) fragmentFindFragmentByTag2 : null;
            if (collectionFragment != null) {
                in.swiggy.android.feature.collection.k0 k0Var = (in.swiggy.android.feature.collection.k0) collectionFragment.u1();
                zVarB5 = k0Var != null ? k0Var.b5() : null;
                if (zVarB5 != null) {
                    zVarB5.a();
                }
            }
        }
    }
}
