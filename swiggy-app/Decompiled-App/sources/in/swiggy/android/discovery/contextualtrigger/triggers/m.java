package in.swiggy.android.discovery.contextualtrigger.triggers;

import androidx.lifecycle.MutableLiveData;
import java.util.HashSet;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MutableLiveData f41758a;
    public static final MutableLiveData b;

    static {
        MutableLiveData mutableLiveData = new MutableLiveData(new HashSet());
        f41758a = mutableLiveData;
        b = mutableLiveData;
    }

    public static MutableLiveData a() {
        return b;
    }

    public static void b(HashSet hashSet) {
        f41758a.postValue(hashSet);
    }
}
