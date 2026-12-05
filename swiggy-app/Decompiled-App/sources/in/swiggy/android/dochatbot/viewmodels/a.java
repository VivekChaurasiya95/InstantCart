package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import java.util.List;
import kotlin.collections.a0;
import kotlin.random.Random;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f45615a;
    public u1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f45616c = new ObservableField("Gourmet food");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f45617d = new ObservableBoolean(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f45618e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f45619f = new ObservableInt(-2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f45620g = a0.j("Chef mode on...", "Simmering a sec...", "Almost ready to serve...", "Just adding final garnish...", "Chewing on that thought...", "Cooking up something...", "Taste buds in deep thought...", "Stirring some ideas...", "Just brewing on it...", "Marinating that idea...", "A dash of patience...", "Slicing through thoughts...", "Cooking this just right...", "Sprinkling a few ideas...", "Seasoning the thought...", "Tossing around options...");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f45621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f45622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f45623j;

    public a(in.swiggy.android.dochatbot.model.a aVar, r rVar) {
        this.f45615a = rVar;
    }

    public final void a(boolean z) {
        this.f45622i = false;
        this.f45618e.f(false);
        this.f45617d.f(false);
        if (z) {
            try {
                u1 u1Var = this.b;
                if (u1Var != null) {
                    u1Var.e(null);
                }
            } catch (Exception unused) {
            }
            this.b = null;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f45619f.f(-1);
        Random.Default r0 = Random.f87473a;
        int size = this.f45620g.size();
        r0.getClass();
        this.f45621h = Random.b.c(size);
        ObservableBoolean observableBoolean = this.f45617d;
        observableBoolean.f(true);
        observableBoolean.b();
    }
}
