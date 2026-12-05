package in.swiggy.android.accounts.toing;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29700a = 1;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29701c;

    public /* synthetic */ g(i iVar, String str) {
        this.b = iVar;
        this.f29701c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object failure;
        int i2 = this.f29700a;
        Object obj = this.f29701c;
        i iVar = this.b;
        switch (i2) {
            case 0:
                String value = ((IFeatureFlags) obj).getValue("android_toing_referral_configs");
                if (value == null) {
                    value = "{\"referral_image_id\":\"Toing/share_img.png\",\"title\":\"Share the joy\",\"message\":\"Download Toing to enjoy food you like, at prices you'll love!\nhttps://toing.onelink.me/Jd2Z/h5rsgwwl\", \"refer_section_title\":\"Share the joy\",\"refer_section_subtitle\":\"Delicious deals, even better together\"}";
                }
                try {
                    k kVar = Result.b;
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    aVar.getClass();
                    failure = (e) aVar.b(value, e.Companion.serializer());
                    break;
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
                aVar2.getClass();
                Object objB = aVar2.b("{\"referral_image_id\":\"Toing/share_img.png\",\"title\":\"Share the joy\",\"message\":\"Download Toing to enjoy food you like, at prices you'll love!\nhttps://toing.onelink.me/Jd2Z/h5rsgwwl\", \"refer_section_title\":\"Share the joy\",\"refer_section_subtitle\":\"Delicious deals, even better together\"}", e.Companion.serializer());
                if (failure instanceof Result.Failure) {
                    failure = objB;
                }
                e eVar = (e) failure;
                in.swiggy.android.accounts.fragmentservices.impl.e eVar2 = iVar.L3;
                if (eVar2 == null) {
                    Intrinsics.l("imagePreFetcher");
                    throw null;
                }
                String str = eVar.b;
                str.getClass();
                n.w(b1.f87717a, null, null, new ImagePreFetcher$prefetchImages$1(eVar2, j.a((j) eVar2.f29598c, BusinessLine.Food, null, null, false, false, 974).b(0, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) eVar2.b)).b.d(), str), null), 3);
                return eVar;
            default:
                String str2 = (String) obj;
                dagger.a aVar3 = iVar.O3;
                if (aVar3 == null) {
                    Intrinsics.l("foodRatingAppRatingStore");
                    throw null;
                }
                b bVar = (b) aVar3.get();
                bVar.getClass();
                SharedPreferences.Editor editorEdit = bVar.f29693a.edit();
                editorEdit.putString("toing_food_rating_last_shown_sid", str2);
                editorEdit.apply();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g(IFeatureFlags iFeatureFlags, i iVar) {
        this.f29701c = iFeatureFlags;
        this.b = iVar;
    }
}
