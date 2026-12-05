package in.swiggy.android.swiggylynx.plugin.location;

import androidx.databinding.ObservableField;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f65391a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f65392c;

    public e(in.swiggy.koordinates.compass.core.b bVar, d0 d0Var) {
        bVar.getClass();
        d0Var.getClass();
        this.f65391a = bVar;
        this.b = d0Var;
        this.f65392c = new ObservableField();
    }

    public final void a() {
        n.w(this.b, null, null, new LocationHandler$subscribeToLocationChanges$1(this, null), 3);
    }
}
