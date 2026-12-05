package in.swiggy.android.dash.bulletText;

import androidx.databinding.ObservableArrayList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40779a;
    public final ObservableArrayList b;

    public b(String str, ArrayList arrayList) {
        str.getClass();
        arrayList.getClass();
        this.f40779a = str;
        this.b = new ObservableArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.b.add(new a((String) it.next()));
        }
    }
}
