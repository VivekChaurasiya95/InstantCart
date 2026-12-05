package in.swiggy.android.commonapp.search.compose.suggestion;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.lottieloader.ScreenName;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31767a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f31767a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String value;
        int i2 = this.f31767a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj;
                Object objB = in.swiggy.android.widget.searchsuggestion.loading.compose.h.f78247a;
                try {
                    in.swiggy.android.mvvm.base.a aVarA = fVar.f31771a.a(ScreenName.SEARCH_AUTO_SUGGEST, -1, ConfiguredSearchSuggestionLoadingSlotSource$resolvePresentation$loadingViewModel$1.b);
                    try {
                        if (aVarA instanceof in.swiggy.android.lottieloader.l) {
                            objB = f.b((in.swiggy.android.lottieloader.l) aVarA);
                        }
                        break;
                    } catch (Exception unused) {
                    } finally {
                        f.a(aVarA);
                    }
                } catch (Exception unused2) {
                }
                return objB;
            case 1:
                try {
                    value = ((g) obj).f31775a.getValue("search_query_length");
                    break;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused3) {
                    value = null;
                }
                if (value == null) {
                    value = APIConstants.AUTH_OUTSIDE_PAYU;
                }
                Integer intOrNull = StringsKt.toIntOrNull(value);
                return Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 2);
            default:
                ((in.swiggy.android.widget.compose.kit.y) obj).f69998a.invoke(new i(0));
                return Unit.f87273a;
        }
    }
}
