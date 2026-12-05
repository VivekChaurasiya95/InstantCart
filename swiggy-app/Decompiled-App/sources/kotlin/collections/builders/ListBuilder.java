package kotlin.collections.builders;

import androidx.work.impl.model.p;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000b*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0003\f\r\u000eJ\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lkotlin/collections/builders/ListBuilder;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/k;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "kotlin/collections/builders/c", "kotlin/collections/builders/d", "BuilderSubList", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ListBuilder<E> extends kotlin.collections.k implements List<E>, RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final c f87295d = new c(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ListBuilder f87296e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f87297a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f87298c;

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.f87298c = true;
        f87296e = listBuilder;
    }

    public ListBuilder(int i2) {
        if (i2 >= 0) {
            this.f87297a = new Object[i2];
        } else {
            com.google.gson.internal.c.t("capacity must be non-negative.");
            throw null;
        }
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f87298c) {
            return new SerializedCollection(0, this);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        d();
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int i3 = this.b;
        cVar.getClass();
        kotlin.collections.c.c(i2, i3);
        ((AbstractList) this).modCount++;
        f(i2, 1);
        this.f87297a[i2] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        d();
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int i3 = this.b;
        cVar.getClass();
        kotlin.collections.c.c(i2, i3);
        int size = collection.size();
        b(i2, collection, size);
        return size > 0;
    }

    public final void b(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        f(i2, i3);
        Iterator<E> it = collection.iterator();
        for (int i4 = 0; i4 < i3; i4++) {
            this.f87297a[i2 + i4] = it.next();
        }
    }

    public final void c(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        f(i2, 1);
        this.f87297a[i2] = obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        i(0, this.b);
    }

    public final void d() {
        if (this.f87298c) {
            p.k();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f87297a;
            int i2 = this.b;
            if (i2 == list.size()) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (Intrinsics.e(objArr[i3], list.get(i3))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i2, int i3) {
        int i4 = this.b + i3;
        if (i4 < 0) {
            com.google.gson.internal.c.e();
            return;
        }
        Object[] objArr = this.f87297a;
        if (i4 > objArr.length) {
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int length = objArr.length;
            cVar.getClass();
            int iE = kotlin.collections.c.e(length, i4);
            Object[] objArr2 = this.f87297a;
            objArr2.getClass();
            this.f87297a = Arrays.copyOf(objArr2, iE);
        }
        Object[] objArr3 = this.f87297a;
        u.g(objArr3, i2 + i3, objArr3, i2, this.b);
        this.b += i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int i3 = this.b;
        cVar.getClass();
        kotlin.collections.c.b(i2, i3);
        return this.f87297a[i2];
    }

    @Override // kotlin.collections.k
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final Object h(int i2) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f87297a;
        Object obj = objArr[i2];
        u.g(objArr, i2, objArr, i2 + 1, this.b);
        Object[] objArr2 = this.f87297a;
        int i3 = this.b - 1;
        objArr2.getClass();
        objArr2[i3] = null;
        this.b--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f87297a;
        int i2 = this.b;
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f87297a;
        u.g(objArr, i2, objArr, i2 + i3, this.b);
        Object[] objArr2 = this.f87297a;
        int i4 = this.b;
        com.google.android.play.core.appupdate.b.F0(objArr2, i4 - i3, i4);
        this.b -= i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (Intrinsics.e(this.f87297a[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i2, int i3, Collection collection, boolean z) {
        Object[] objArr;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr = this.f87297a;
            if (i4 >= i3) {
                break;
            }
            int i6 = i2 + i4;
            if (collection.contains(objArr[i6]) == z) {
                Object[] objArr2 = this.f87297a;
                i4++;
                objArr2[i5 + i2] = objArr2[i6];
                i5++;
            } else {
                i4++;
            }
        }
        int i7 = i3 - i5;
        u.g(objArr, i2 + i5, objArr, i3 + i2, this.b);
        Object[] objArr3 = this.f87297a;
        int i8 = this.b;
        com.google.android.play.core.appupdate.b.F0(objArr3, i8 - i7, i8);
        if (i7 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.b -= i7;
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i2 = this.b - 1; i2 >= 0; i2--) {
            if (Intrinsics.e(this.f87297a[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int i3 = this.b;
        cVar.getClass();
        kotlin.collections.c.c(i2, i3);
        return new d(this, i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        d();
        return j(0, this.b, collection, false) > 0;
    }

    @Override // kotlin.collections.k
    public final Object removeAt(int i2) {
        d();
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int i3 = this.b;
        cVar.getClass();
        kotlin.collections.c.b(i2, i3);
        return h(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        d();
        return j(0, this.b, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        d();
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int i3 = this.b;
        cVar.getClass();
        kotlin.collections.c.b(i2, i3);
        Object[] objArr = this.f87297a;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int i4 = this.b;
        cVar.getClass();
        kotlin.collections.c.d(i2, i3, i4);
        return new BuilderSubList(this.f87297a, i2, i3 - i2, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i2 = this.b;
        Object[] objArr2 = this.f87297a;
        if (length < i2) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        u.g(objArr2, 0, objArr, 0, i2);
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return com.google.android.play.core.appupdate.b.G(this.f87297a, 0, this.b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public /* synthetic */ ListBuilder(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 10 : i2);
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0001\u0010J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/k;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "kotlin/collections/builders/b", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class BuilderSubList<E> extends kotlin.collections.k implements List<E>, RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object[] f87299a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f87300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final BuilderSubList f87301d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ListBuilder f87302e;

        public BuilderSubList(Object[] objArr, int i2, int i3, BuilderSubList builderSubList, ListBuilder listBuilder) {
            objArr.getClass();
            listBuilder.getClass();
            this.f87299a = objArr;
            this.b = i2;
            this.f87300c = i3;
            this.f87301d = builderSubList;
            this.f87302e = listBuilder;
            ((AbstractList) this).modCount = ((AbstractList) listBuilder).modCount;
        }

        private final void readObject(ObjectInputStream input) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() throws NotSerializableException {
            if (this.f87302e.f87298c) {
                return new SerializedCollection(0, this);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i2, Object obj) {
            f();
            d();
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int i3 = this.f87300c;
            cVar.getClass();
            kotlin.collections.c.c(i2, i3);
            c(this.b + i2, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i2, Collection collection) {
            collection.getClass();
            f();
            d();
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int i3 = this.f87300c;
            cVar.getClass();
            kotlin.collections.c.c(i2, i3);
            int size = collection.size();
            b(this.b + i2, collection, size);
            return size > 0;
        }

        public final void b(int i2, Collection collection, int i3) {
            ((AbstractList) this).modCount++;
            ListBuilder listBuilder = this.f87302e;
            BuilderSubList builderSubList = this.f87301d;
            if (builderSubList != null) {
                builderSubList.b(i2, collection, i3);
            } else {
                ListBuilder listBuilder2 = ListBuilder.f87296e;
                listBuilder.b(i2, collection, i3);
            }
            this.f87299a = listBuilder.f87297a;
            this.f87300c += i3;
        }

        public final void c(int i2, Object obj) {
            ((AbstractList) this).modCount++;
            ListBuilder listBuilder = this.f87302e;
            BuilderSubList builderSubList = this.f87301d;
            if (builderSubList != null) {
                builderSubList.c(i2, obj);
            } else {
                ListBuilder listBuilder2 = ListBuilder.f87296e;
                listBuilder.c(i2, obj);
            }
            this.f87299a = listBuilder.f87297a;
            this.f87300c++;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            f();
            d();
            i(this.b, this.f87300c);
        }

        public final void d() {
            if (((AbstractList) this.f87302e).modCount == ((AbstractList) this).modCount) {
                return;
            }
            defpackage.e.h();
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            d();
            if (obj == this) {
                return true;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                Object[] objArr = this.f87299a;
                int i2 = this.f87300c;
                if (i2 == list.size()) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (Intrinsics.e(objArr[this.b + i3], list.get(i3))) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final void f() {
            if (this.f87302e.f87298c) {
                p.k();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i2) {
            d();
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int i3 = this.f87300c;
            cVar.getClass();
            kotlin.collections.c.b(i2, i3);
            return this.f87299a[this.b + i2];
        }

        @Override // kotlin.collections.k
        /* JADX INFO: renamed from: getSize */
        public final int getB() {
            d();
            return this.f87300c;
        }

        public final Object h(int i2) {
            Object objH;
            ((AbstractList) this).modCount++;
            BuilderSubList builderSubList = this.f87301d;
            if (builderSubList != null) {
                objH = builderSubList.h(i2);
            } else {
                ListBuilder listBuilder = ListBuilder.f87296e;
                objH = this.f87302e.h(i2);
            }
            this.f87300c--;
            return objH;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            d();
            Object[] objArr = this.f87299a;
            int i2 = this.f87300c;
            int iHashCode = 1;
            for (int i3 = 0; i3 < i2; i3++) {
                Object obj = objArr[this.b + i3];
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
            return iHashCode;
        }

        public final void i(int i2, int i3) {
            if (i3 > 0) {
                ((AbstractList) this).modCount++;
            }
            BuilderSubList builderSubList = this.f87301d;
            if (builderSubList != null) {
                builderSubList.i(i2, i3);
            } else {
                ListBuilder listBuilder = ListBuilder.f87296e;
                this.f87302e.i(i2, i3);
            }
            this.f87300c -= i3;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            d();
            for (int i2 = 0; i2 < this.f87300c; i2++) {
                if (Intrinsics.e(this.f87299a[this.b + i2], obj)) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            d();
            return this.f87300c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator iterator() {
            return listIterator(0);
        }

        public final int j(int i2, int i3, Collection collection, boolean z) {
            int iJ;
            BuilderSubList builderSubList = this.f87301d;
            if (builderSubList != null) {
                iJ = builderSubList.j(i2, i3, collection, z);
            } else {
                ListBuilder listBuilder = ListBuilder.f87296e;
                iJ = this.f87302e.j(i2, i3, collection, z);
            }
            if (iJ > 0) {
                ((AbstractList) this).modCount++;
            }
            this.f87300c -= iJ;
            return iJ;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            d();
            for (int i2 = this.f87300c - 1; i2 >= 0; i2--) {
                if (Intrinsics.e(this.f87299a[this.b + i2], obj)) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator listIterator(int i2) {
            d();
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int i3 = this.f87300c;
            cVar.getClass();
            kotlin.collections.c.c(i2, i3);
            return new b(this, i2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            f();
            d();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                removeAt(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(Collection collection) {
            collection.getClass();
            f();
            d();
            return j(this.b, this.f87300c, collection, false) > 0;
        }

        @Override // kotlin.collections.k
        public final Object removeAt(int i2) {
            f();
            d();
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int i3 = this.f87300c;
            cVar.getClass();
            kotlin.collections.c.b(i2, i3);
            return h(this.b + i2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(Collection collection) {
            collection.getClass();
            f();
            d();
            return j(this.b, this.f87300c, collection, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i2, Object obj) {
            f();
            d();
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int i3 = this.f87300c;
            cVar.getClass();
            kotlin.collections.c.b(i2, i3);
            Object[] objArr = this.f87299a;
            int i4 = this.b + i2;
            Object obj2 = objArr[i4];
            objArr[i4] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List subList(int i2, int i3) {
            kotlin.collections.c cVar = kotlin.collections.f.Companion;
            int i4 = this.f87300c;
            cVar.getClass();
            kotlin.collections.c.d(i2, i3, i4);
            return new BuilderSubList(this.f87299a, this.b + i2, i3 - i2, this, this.f87302e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray(Object[] objArr) {
            objArr.getClass();
            d();
            int length = objArr.length;
            int i2 = this.f87300c;
            Object[] objArr2 = this.f87299a;
            int i3 = this.b;
            if (length < i2) {
                Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i3, i2 + i3, objArr.getClass());
                objArrCopyOfRange.getClass();
                return objArrCopyOfRange;
            }
            u.g(objArr2, 0, objArr, i3, i2 + i3);
            int i4 = this.f87300c;
            if (i4 < objArr.length) {
                objArr[i4] = null;
            }
            return objArr;
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            d();
            return com.google.android.play.core.appupdate.b.G(this.f87299a, this.b, this.f87300c, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(Object obj) {
            f();
            d();
            c(this.b + this.f87300c, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection collection) {
            collection.getClass();
            f();
            d();
            int size = collection.size();
            b(this.b + this.f87300c, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray() {
            d();
            Object[] objArr = this.f87299a;
            int i2 = this.f87300c;
            int i3 = this.b;
            return u.k(objArr, i3, i2 + i3);
        }
    }

    public ListBuilder() {
        this(0, 1, null);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i2 = this.b;
        ((AbstractList) this).modCount++;
        f(i2, 1);
        this.f87297a[i2] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        d();
        int size = collection.size();
        b(this.b, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return u.k(this.f87297a, 0, this.b);
    }
}
