package org.apache.commons.io.serialization;

import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89004a;
    public final /* synthetic */ List b;

    public /* synthetic */ a(List list, int i2) {
        this.f89004a = i2;
        this.b = list;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2;
        int i2 = this.f89004a;
        List list = this.b;
        switch (i2) {
            case 0:
                obj2 = (FullClassNameMatcher) obj;
                break;
            default:
                obj2 = (WildcardClassNameMatcher) obj;
                break;
        }
        list.add(obj2);
    }
}
