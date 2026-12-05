package in.swiggy.android.widget.lottie.compose;

import androidx.compose.runtime.d0;
import androidx.compose.runtime.h1;
import app.rive.runtime.kotlin.RiveAnimationView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74753a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f74753a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f74753a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((d0) obj).getClass();
                return new androidx.activity.compose.e((RiveAnimationView) obj2, 18);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((h1) obj2).setValue(bool);
                return Unit.f87273a;
            default:
                Map map = (Map) obj2;
                com.airbnb.lottie.value.b bVar = (com.airbnb.lottie.value.b) obj;
                bVar.getClass();
                CharSequence charSequence = (CharSequence) bVar.f14588c;
                String string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                String str = (String) map.get(string);
                return str != null ? str : string;
        }
    }
}
