package in.swiggy.android.payment.services.eligibility;

import android.app.PendingIntent;
import android.content.IntentSender;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.rating.compose.screen.o;
import in.swiggy.android.repositories.cart.services.CartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.h;
import in.swiggy.android.searchpagecommons.k;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements io.reactivex.functions.b, io.reactivex.functions.d, io.reactivex.functions.c, com.google.android.gms.tasks.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61757a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f61757a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) throws Exception {
        int i2 = this.f61757a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.nux.login.b) obj2).invoke(obj);
                break;
            case 1:
                ((b) obj2).invoke(obj);
                break;
            case 2:
            case 9:
            case 10:
            case 11:
            case 15:
            case 16:
            case 17:
            case 18:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 20:
            default:
                ((in.swiggy.android.nux.login.b) obj2).invoke(obj);
                break;
            case 3:
                ((in.swiggy.android.orderdetails.viewmodel.account.c) obj2).invoke(obj);
                break;
            case 4:
                ((c) obj2).invoke(obj);
                break;
            case 5:
                ((in.swiggy.android.orderdetails.viewmodel.account.c) obj2).invoke(obj);
                break;
            case 6:
                ((in.swiggy.android.nux.login.b) obj2).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.nux.login.b) obj2).invoke(obj);
                break;
            case 8:
                ((c) obj2).invoke(obj);
                break;
            case 12:
                ((o) obj2).invoke(obj);
                break;
            case 13:
                ((in.swiggy.android.reels.fragment.d) obj2).invoke(obj);
                break;
            case 14:
                ((in.swiggy.android.reels.fragment.d) obj2).invoke(obj);
                break;
            case 21:
                ((in.swiggy.android.nux.login.b) obj2).invoke(obj);
                break;
            case 22:
                ((in.swiggy.android.referral.c) obj2).invoke(obj);
                break;
            case 23:
                ((in.swiggy.android.rive.c) obj2).invoke(obj);
                break;
            case 24:
                ((in.swiggy.android.rx.favorite.usecase.b) obj2).invoke(obj);
                break;
            case 25:
                ((in.swiggy.android.referral.c) obj2).invoke(obj);
                break;
            case 26:
                ((in.swiggy.android.rx.favorite.usecase.b) obj2).invoke(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.referral.c) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f61757a;
        Object obj2 = this.b;
        switch (i2) {
            case 9:
                obj.getClass();
                return (Response) ((in.swiggy.android.nux.login.b) obj2).invoke(obj);
            case 15:
                return CartServiceProvider.subscribeActiveCartEntries$lambda$1((in.swiggy.android.repositories.cart.services.d) obj2, obj);
            case 16:
                return CartServiceProvider.subscribeActiveCartEntriesForScope$lambda$1((in.swiggy.android.orderdetails.viewmodel.account.c) obj2, obj);
            case 17:
                return CartServiceProvider.subscribeAllActiveCartEntries$lambda$1((in.swiggy.android.repositories.cart.services.d) obj2, obj);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return MroCartService.subscribeCartChangesForScope$lambda$0$3((h) obj2, obj);
            default:
                return MroCartService.subscribeCartChangesForScope$lambda$0$5((h) obj2, obj);
        }
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        PendingIntent pendingIntent;
        in.swiggy.android.permission.gps.b bVar = (in.swiggy.android.permission.gps.b) this.b;
        ResolvableApiException resolvableApiException = exc instanceof ResolvableApiException ? (ResolvableApiException) exc : null;
        IntentSender intentSender = (resolvableApiException == null || (pendingIntent = resolvableApiException.f20577a.f20592c) == null) ? null : pendingIntent.getIntentSender();
        if (intentSender != null) {
            try {
                bVar.b().a(new IntentSenderRequest(intentSender, null, 0, 0));
            } catch (Exception unused) {
                bVar.f62165a.invoke(Boolean.FALSE);
            }
        }
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        int i2 = this.f61757a;
        Object obj2 = this.b;
        switch (i2) {
            case 2:
                obj.getClass();
                return ((Boolean) ((c) obj2).invoke(obj)).booleanValue();
            case 18:
                return MroCartService.subscribeCartChangesForScope$lambda$0$1((in.swiggy.android.header_widget.c) obj2, obj);
            default:
                obj.getClass();
                return ((Boolean) ((k) obj2).invoke(obj)).booleanValue();
        }
    }
}
