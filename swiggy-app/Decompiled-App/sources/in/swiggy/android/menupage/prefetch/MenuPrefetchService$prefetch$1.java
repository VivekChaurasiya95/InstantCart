package in.swiggy.android.menupage.prefetch;

import android.os.SystemClock;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.menu.IMenuListingAPI;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.prefetch.MenuPrefetchService$prefetch$1", f = "MenuPrefetchService.kt", l = {43}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuPrefetchService$prefetch$1 extends SuspendLambda implements Function1<d<? super Response<com.swiggy.gandalf.widgets.v2.Response>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56474a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f56475c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuPrefetchService$prefetch$1(c cVar, a aVar, d dVar) {
        super(1, dVar);
        this.b = cVar;
        this.f56475c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(d dVar) {
        return new MenuPrefetchService$prefetch$1(this.b, this.f56475c, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((MenuPrefetchService$prefetch$1) create((d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object menuListing;
        a aVar = this.f56475c;
        String str = aVar.f56476a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56474a;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.dochatbot.databinding.b bVar = this.b.f56483a;
                String str2 = aVar.f56476a;
                boolean z = aVar.b;
                double d2 = aVar.f56477c;
                double d3 = aVar.f56478d;
                PostableMenuRequest postableMenuRequestI = com.google.android.play.core.splitinstall.l.i(aVar.f56479e);
                String str3 = aVar.f56480f;
                Map<String, String> map = aVar.f56481g;
                this.f56474a = 1;
                menuListing = ((IMenuListingAPI) bVar.b).getMenuListing(str2, z, d2, d3, str3, postableMenuRequestI, map, this);
                if (menuListing == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
                menuListing = obj;
            }
            Response response = (Response) menuListing;
            w.e("MenuPrefetchMeasurement", "MENU_API_END source=prefetch restaurant=" + str + " uptime=" + SystemClock.uptimeMillis());
            return response;
        } catch (Throwable th) {
            w.e("MenuPrefetchMeasurement", "MENU_API_END source=prefetch restaurant=" + str + " uptime=" + SystemClock.uptimeMillis());
            throw th;
        }
    }
}
