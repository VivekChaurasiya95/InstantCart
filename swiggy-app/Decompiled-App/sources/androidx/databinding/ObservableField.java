package androidx.databinding;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableField<T> extends c implements Serializable {
    static final long serialVersionUID = 1;
    public Object b;

    public ObservableField(Object obj) {
        this.b = obj;
    }

    public Object e() {
        return this.b;
    }

    public final void f(Object obj) {
        if (obj != this.b) {
            this.b = obj;
            b();
        }
    }
}
