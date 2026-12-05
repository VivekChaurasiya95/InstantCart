package in.swiggy.android.commonsui.bindingadapters;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonsui.utils.AssetType;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.datamodel.SwiggyOneInfo$AnimationType;
import in.swiggy.dls.componentkit.tabs.MediaItemView;
import in.swiggy.dls.im.componentkit.items.CreativeImage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements com.airbnb.lottie.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32189a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32191d;

    public /* synthetic */ k(com.airbnb.lottie.d0 d0Var, CreativeImage creativeImage, in.swiggy.dls.im.componentkit.items.i iVar, String str) {
        this.f32189a = 7;
        this.f32190c = creativeImage;
        this.f32191d = iVar;
        this.b = str;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        String string;
        Object failure;
        in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar;
        in.swiggy.dls.componentkit.dineout.loyalty.a aVar2;
        String string2;
        int i2 = this.f32189a;
        Object obj2 = this.b;
        Object obj3 = this.f32191d;
        Object obj4 = this.f32190c;
        switch (i2) {
            case 0:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) obj4;
                String str = (String) obj2;
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) obj3;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                if (jVar != null) {
                    dLSLottieAnimationView.setComposition(jVar);
                    dLSLottieAnimationView.setTag(in.swiggy.android.commonsui.ui.j.bottom_bar_lottie_url, str);
                    dLSLottieAnimationView.setTag(-321, str);
                    dLSLottieAnimationView.setImageAssetsFolder("remote_lottie_images/");
                    shimmerFrameLayout.stopShimmer();
                    shimmerFrameLayout.setVisibility(8);
                    dLSLottieAnimationView.j();
                }
                break;
            case 1:
                com.airbnb.lottie.d0 d0Var = (com.airbnb.lottie.d0) obj4;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj3;
                String str2 = (String) obj2;
                com.airbnb.lottie.j jVar2 = (com.airbnb.lottie.j) obj;
                if (jVar2 != null) {
                    lottieAnimationView.setComposition(jVar2);
                    lottieAnimationView.setImageAssetsFolder("remote_lottie_images/");
                }
                d0Var.a(new com.swiggy.android.dw.renderer.view.ui.view.d(str2, 1));
                break;
            case 2:
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) obj4;
                in.swiggy.dls.componentkit.addressSelector.datamodel.m mVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.m) obj3;
                int i3 = DiscoveryFragment.v2;
                dLSLottieAnimationView2.setFontAssetDelegate(new in.swiggy.android.dls.utils.a((Context) obj2));
                dLSLottieAnimationView2.setImageAssetsFolder("remote_lottie_images/");
                dLSLottieAnimationView2.setComposition((com.airbnb.lottie.j) obj);
                com.airbnb.lottie.j0 j0Var = new com.airbnb.lottie.j0(dLSLottieAnimationView2);
                for (in.swiggy.dls.componentkit.addressSelector.datamodel.k kVar : mVar.f79974g) {
                    Object objV = CollectionsKt.V(kVar.b.values());
                    if (objV == null || (string = objV.toString()) == null) {
                        string = "-";
                    }
                    j0Var.a(kVar.f79966a, string);
                }
                dLSLottieAnimationView2.setTextDelegate(j0Var);
                dLSLottieAnimationView2.setRepeatMode(mVar.f79975h.intValue());
                dLSLottieAnimationView2.setRepeatCount(mVar.f79976i.intValue());
                dLSLottieAnimationView2.j();
                break;
            case 3:
                ((Function0) obj4).invoke();
                ((ViewGroup) obj2).removeView((FrameLayout) obj3);
                break;
            case 4:
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) obj4;
                in.swiggy.android.commonsui.utils.f fVar = (in.swiggy.android.commonsui.utils.f) obj3;
                String str3 = (String) obj2;
                com.airbnb.lottie.j jVar3 = (com.airbnb.lottie.j) obj;
                try {
                    kotlin.k kVar2 = Result.b;
                    lottieAnimationView2.setComposition(jVar3);
                    failure = Unit.f87273a;
                } catch (Throwable th) {
                    kotlin.k kVar3 = Result.b;
                    failure = new Result.Failure(th);
                }
                Throwable thA = Result.a(failure);
                if (thA == null) {
                    lottieAnimationView2.setRepeatCount(-1);
                    lottieAnimationView2.setRepeatMode(2);
                    Object tag = lottieAnimationView2.getTag(in.swiggy.android.widget.clustercard.x.cluster_card_lottie_should_animate_tag);
                    Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                    if (bool != null ? bool.booleanValue() : false) {
                        lottieAnimationView2.j();
                    }
                } else {
                    lottieAnimationView2.f();
                    if (fVar != null) {
                        try {
                            fVar.a(AssetType.LOTTIE, str3, new in.swiggy.android.commonsui.utils.c(thA));
                        } catch (Throwable th2) {
                            kotlin.k kVar4 = Result.b;
                            new Result.Failure(th2);
                            return;
                        }
                    }
                }
                break;
            case 5:
                DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) obj4;
                BaseAddressSelectorItem baseAddressSelectorItem = (BaseAddressSelectorItem) obj2;
                in.swiggy.dls.componentkit.addressSelector.datamodel.m mVar2 = (in.swiggy.dls.componentkit.addressSelector.datamodel.m) obj3;
                int i4 = BaseAddressSelectorItem.p;
                dLSLottieAnimationView3.setImageAssetsFolder("remote_lottie_images/");
                dLSLottieAnimationView3.setComposition((com.airbnb.lottie.j) obj);
                ArrayList<in.swiggy.dls.componentkit.addressSelector.datamodel.k> arrayList = mVar2.f79974g;
                int iA = o0.a(kotlin.collections.b0.q(arrayList, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (in.swiggy.dls.componentkit.addressSelector.datamodel.k kVar5 : arrayList) {
                    Object objV2 = CollectionsKt.V(kVar5.b.values());
                    if (objV2 == null || (string2 = objV2.toString()) == null) {
                        string2 = "";
                    }
                    linkedHashMap.put(kVar5.f79966a, string2);
                }
                com.airbnb.lottie.j0 j0Var2 = new com.airbnb.lottie.j0(dLSLottieAnimationView3);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    j0Var2.a((String) entry.getKey(), (String) entry.getValue());
                }
                dLSLottieAnimationView3.setTextDelegate(j0Var2);
                dLSLottieAnimationView3.setRepeatMode(mVar2.f79975h.intValue());
                dLSLottieAnimationView3.setRepeatCount(mVar2.f79976i.intValue());
                dLSLottieAnimationView3.j();
                SwiggyOneInfo$AnimationType swiggyOneInfo$AnimationType = mVar2.f79971d;
                if (swiggyOneInfo$AnimationType == SwiggyOneInfo$AnimationType.ANIMATION_TYPE_WIDGET_JERKY && (aVar = baseAddressSelectorItem.model) != null && (aVar2 = aVar.f79945k) != null) {
                    int iIntValue = mVar2.f79972e.intValue();
                    Integer num = mVar2.f79973f;
                    int iIntValue2 = num != null ? num.intValue() : 0;
                    swiggyOneInfo$AnimationType.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferences = aVar2.f80869a;
                    long j2 = sharedPreferences.getLong("lastTriggerTime", 0L);
                    int i5 = sharedPreferences.getInt("currentCount", 0);
                    if (jCurrentTimeMillis - j2 > ((long) iIntValue2) * 86400000) {
                        aVar2.a(1, jCurrentTimeMillis);
                    } else if (i5 <= iIntValue) {
                        aVar2.a(i5 + 1, j2);
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dLSLottieAnimationView3, "translationX", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -10.0f, 10.0f, -10.0f, 8.0f, -8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat.setDuration(500L);
                    objectAnimatorOfFloat.setRepeatMode(1);
                    objectAnimatorOfFloat.setRepeatCount(1);
                    objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
                    objectAnimatorOfFloat.start();
                    break;
                }
                break;
            case 6:
                LottieAnimationView lottieAnimationView3 = (LottieAnimationView) obj2;
                in.swiggy.dls.componentkit.tabs.f fVar2 = (in.swiggy.dls.componentkit.tabs.f) obj3;
                ((AppCompatImageView) ((MediaItemView) obj4).f82109a.f44996e).setVisibility(8);
                lottieAnimationView3.setComposition((com.airbnb.lottie.j) obj);
                lottieAnimationView3.setVisibility(0);
                lottieAnimationView3.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lottieAnimationView3.setRepeatCount(fVar2.b);
                lottieAnimationView3.setRepeatMode(fVar2.f82136c);
                lottieAnimationView3.j();
                break;
            default:
                CreativeImage.e((CreativeImage) obj4, (in.swiggy.dls.im.componentkit.items.i) obj3, (String) obj2, (Throwable) obj);
                break;
        }
    }

    public /* synthetic */ k(int i2, Object obj, Object obj2, Object obj3) {
        this.f32189a = i2;
        this.f32190c = obj;
        this.b = obj2;
        this.f32191d = obj3;
    }

    public /* synthetic */ k(Object obj, Object obj2, String str, int i2) {
        this.f32189a = i2;
        this.f32190c = obj;
        this.f32191d = obj2;
        this.b = str;
    }
}
