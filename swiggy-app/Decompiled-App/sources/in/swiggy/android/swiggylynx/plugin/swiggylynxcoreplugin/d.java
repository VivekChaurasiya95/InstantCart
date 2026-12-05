package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import android.content.Intent;

/* JADX INFO: loaded from: classes7.dex */
public interface d extends com.swiggy.lynx.plugin.a {
    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    default void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    default boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
