package com.newrelic.agent.android.aei;

import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import java.io.File;
import java.nio.file.Path;
import java.util.Set;
import java.util.function.Predicate;
import org.apache.commons.io.ByteOrderMark;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.WildcardFilter;
import org.apache.commons.io.input.BOMInputStream;
import org.apache.commons.io.monitor.FileAlterationListener;
import org.apache.commons.io.monitor.FileAlterationObserver;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24890a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f24890a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f24890a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return AEISessionMapper.lambda$erase$1((Set) obj2, (Integer) obj);
            case 1:
                return ((Boolean) ((in.swiggy.address.searchLocation.service.deleteAddress.a) obj2).invoke(obj)).booleanValue();
            case 2:
                return ((Boolean) ((r1) obj2).invoke(obj)).booleanValue();
            case 3:
                return ((IOFileFilter) obj2).accept((File) obj);
            case 4:
                return WildcardFilter.lambda$accept$2((Path) obj2, (String) obj);
            case 5:
                return ((BOMInputStream) obj2).matches((ByteOrderMark) obj);
            case 6:
                return ((FileAlterationObserver) obj2).equals((FileAlterationObserver) obj);
            default:
                return ((FileAlterationListener) obj2).equals((FileAlterationListener) obj);
        }
    }
}
