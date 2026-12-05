package in.swiggy.android.swiggylynx.plugin.overlayplugin;

import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final OverlayOpenResponsePayload b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f65427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f65428d;

    public d(OverlayOpenResponsePayload overlayOpenResponsePayload, Function0 function0, Function1 function1) {
        this.b = overlayOpenResponsePayload;
        this.f65427c = function0;
        this.f65428d = function1;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b, a.f65426c);
    }
}
