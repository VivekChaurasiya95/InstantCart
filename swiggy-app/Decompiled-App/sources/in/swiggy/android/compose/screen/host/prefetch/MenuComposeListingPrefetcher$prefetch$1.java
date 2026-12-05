package in.swiggy.android.compose.screen.host.prefetch;

import android.os.SystemClock;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.prefetch.MenuComposeListingPrefetcher$prefetch$1", f = "MenuComposeListingPrefetcher.kt", l = {93}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeListingPrefetcher$prefetch$1 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35408a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f35409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f35410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeListingPrefetcher$prefetch$1(b bVar, a aVar, String str, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.b = bVar;
        this.f35409c = aVar;
        this.f35410d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new MenuComposeListingPrefetcher$prefetch$1(this.b, this.f35409c, this.f35410d, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((MenuComposeListingPrefetcher$prefetch$1) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object menuListing;
        a aVar = this.f35409c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f35408a;
        String str = this.f35410d;
        try {
            if (i2 == 0) {
                l.b(obj);
                c cVar = this.b.f35416a;
                String str2 = aVar.f35411a;
                double d2 = aVar.b;
                double d3 = aVar.f35412c;
                PostableMenuRequest postableMenuRequest = aVar.f35413d;
                String str3 = aVar.f35414e;
                MapBuilder mapBuilder = aVar.f35415f;
                this.f35408a = 1;
                menuListing = cVar.f35421a.getMenuListing(str2, true, d2, d3, str3, postableMenuRequest, mapBuilder, this);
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
            w.e("MenuPrefetchMeasurement", "MENU_API_END source=compose_prefetch restaurant=" + str + " uptime=" + SystemClock.uptimeMillis());
            return response;
        } catch (Throwable th) {
            w.e("MenuPrefetchMeasurement", "MENU_API_END source=compose_prefetch restaurant=" + str + " uptime=" + SystemClock.uptimeMillis());
            throw th;
        }
    }
}
