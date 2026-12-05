package in.swiggy.android.utils;

import android.content.Context;
import androidx.compose.ui.platform.ComposeView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/utils/ComposeInitializer;", "Landroidx/startup/a;", "", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposeInitializer implements androidx.startup.a {
    @Override // androidx.startup.a
    public final Object create(Context context) {
        context.getClass();
        new ComposeView(context, null, 0, 6, null);
        return Unit.f87273a;
    }

    @Override // androidx.startup.a
    public final List dependencies() {
        return EmptyList.f87280a;
    }
}
