package app.rive.runtime.kotlin;

import android.content.Context;
import app.rive.runtime.kotlin.core.Rive;
import in.juspay.hyper.constants.LogCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lapp/rive/runtime/kotlin/RiveInitializer;", "Landroidx/startup/a;", "", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, CLConstants.CRED_SUB_TYPE_MANDATE_CREATE, "(Landroid/content/Context;)V", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RiveInitializer implements androidx.startup.a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public void m232create(@NotNull Context context) throws Throwable {
        context.getClass();
        Rive.init$default(Rive.INSTANCE, context, null, 2, null);
    }

    @Override // androidx.startup.a
    @NotNull
    public List<Class<? extends androidx.startup.a>> dependencies() {
        return EmptyList.f87280a;
    }

    @Override // androidx.startup.a
    public /* bridge */ /* synthetic */ Object create(Context context) throws Throwable {
        m232create(context);
        return Unit.f87273a;
    }
}
