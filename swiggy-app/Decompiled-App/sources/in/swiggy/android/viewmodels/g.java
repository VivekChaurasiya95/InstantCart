package in.swiggy.android.viewmodels;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.w2;
import androidx.compose.ui.semantics.b0;
import app.rive.runtime.kotlin.RiveAnimationView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.cart.crouton.compose.z;
import in.swiggy.android.widget.compose.kit.s0;
import in.swiggy.android.widget.deal.and.offer.compose.kit.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68488a;

    public /* synthetic */ g(in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar) {
        this.f68488a = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AttributeSet attributeSet = null;
        Object[] objArr = 0;
        switch (this.f68488a) {
            case 0:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 1:
                Response response = (Response) obj;
                response.getClass();
                return in.swiggy.android.mxn_common.helpers.b.L(response);
            case 2:
                return Unit.f87273a;
            case 3:
                return Unit.f87273a;
            case 4:
                return Unit.f87273a;
            case 5:
                RiveAnimationView riveAnimationView = (RiveAnimationView) obj;
                riveAnimationView.getClass();
                riveAnimationView.setOnClickListener(null);
                return Unit.f87273a;
            case 6:
                return Integer.valueOf(((z) obj).f69233c);
            case 7:
                return (Comparable) ((w2) ((z) obj).b.f2600d).getValue();
            case 8:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.z.a(b0Var);
                return Unit.f87273a;
            case 9:
                Throwable th = (Throwable) obj;
                th.getClass();
                w.l("CompactItemViewModel", th);
                return Unit.f87273a;
            case 10:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.z.a(b0Var2);
                return Unit.f87273a;
            case 11:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 12:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 13:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                w.l("CompactItemViewModel", th2);
                return Unit.f87273a;
            case 14:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                w.l("CompactItemViewModelV2", th3);
                return Unit.f87273a;
            case 15:
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.z.a(b0Var3);
                return Unit.f87273a;
            case 16:
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                androidx.compose.ui.semantics.z.a(b0Var4);
                return Unit.f87273a;
            case 17:
                ((in.swiggy.android.widget.compose.kit.i) obj).getClass();
                return Unit.f87273a;
            case 18:
                ((in.swiggy.android.widget.compose.kit.b) obj).getClass();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((s0) obj).getClass();
                return Unit.f87273a;
            case 20:
                ((in.swiggy.android.widget.compose.kit.w) obj).getClass();
                return Unit.f87273a;
            case 21:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 22:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 23:
                ((in.swiggy.android.widget.compose.kit.b) obj).getClass();
                return Unit.f87273a;
            case 24:
                ((s0) obj).getClass();
                return Unit.f87273a;
            case 25:
                ((in.swiggy.android.widget.compose.kit.w) obj).getClass();
                return Unit.f87273a;
            case 26:
                t tVar = (t) obj;
                tVar.getClass();
                return tVar.f70155a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                t tVar2 = (t) obj;
                tVar2.getClass();
                return tVar2.f70155a;
            case 28:
                Context context = (Context) obj;
                context.getClass();
                DlsTextView dlsTextView = new DlsTextView(context, attributeSet, 2, objArr == true ? 1 : 0);
                dlsTextView.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_REGULAR);
                dlsTextView.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
                return dlsTextView;
            default:
                in.swiggy.android.widget.didyoumean.v3.compose.kit.a aVar = (in.swiggy.android.widget.didyoumean.v3.compose.kit.a) obj;
                aVar.getClass();
                return aVar.f70257a;
        }
    }

    public /* synthetic */ g(int i2) {
        this.f68488a = i2;
    }
}
