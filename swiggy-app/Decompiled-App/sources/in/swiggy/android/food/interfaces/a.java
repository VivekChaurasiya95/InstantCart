package in.swiggy.android.food.interfaces;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.discovery.models.ApiSource;

/* JADX INFO: loaded from: classes6.dex */
public interface a {
    default boolean a() {
        return false;
    }

    boolean b(ObservableArrayList observableArrayList);

    default void c(ObservableBoolean observableBoolean) {
        observableBoolean.getClass();
    }

    boolean d();

    boolean e(ObservableArrayList observableArrayList);

    boolean f(ApiSource apiSource);
}
