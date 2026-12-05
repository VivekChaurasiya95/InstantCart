package com.google.common.collect;

import java.util.function.Predicate;
import org.apache.commons.io.filefilter.NameFileFilter;
import org.apache.commons.io.filefilter.PrefixFileFilter;
import org.apache.commons.io.filefilter.SuffixFileFilter;
import org.apache.commons.io.filefilter.WildcardFileFilter;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23035a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23036c;

    public /* synthetic */ e0(int i2, Object obj, Object obj2) {
        this.f23035a = i2;
        this.b = obj;
        this.f23036c = obj2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f23035a;
        Object obj2 = this.f23036c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                return ((o1) obj3).b.apply(obj) && ((Predicate) obj2).test(obj);
            case 1:
                return ((NameFileFilter) obj3).lambda$acceptBaseName$0((String) obj2, (String) obj);
            case 2:
                return ((PrefixFileFilter) obj3).lambda$accept$0((String) obj2, (String) obj);
            case 3:
                return ((SuffixFileFilter) obj3).lambda$accept$0((String) obj2, (String) obj);
            default:
                return ((WildcardFileFilter) obj3).lambda$accept$0((String) obj2, (String) obj);
        }
    }
}
