package in.swiggy.android.deeplinkactivity;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    boolean matches(Intent intent);

    Intent process(Intent intent);
}
