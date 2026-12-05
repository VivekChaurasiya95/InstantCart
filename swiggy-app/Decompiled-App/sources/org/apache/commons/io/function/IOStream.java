package org.apache.commons.io.function;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Spliterators;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.IntFunction;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Collector;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.apache.commons.io.IOExceptionList;

/* JADX INFO: loaded from: classes8.dex */
public interface IOStream<T> extends IOBaseStream<T, IOStream<T>, Stream<T>> {
    static <T> IOStream<T> adapt(Stream<T> stream) {
        return IOStreamAdapter.adapt(stream);
    }

    static <T> IOStream<T> empty() {
        return IOStreamAdapter.adapt(Stream.empty());
    }

    static <T> IOStream<T> iterate(final T t, final IOUnaryOperator<T> iOUnaryOperator) {
        Objects.requireNonNull(iOUnaryOperator);
        return adapt(StreamSupport.stream(Spliterators.spliteratorUnknownSize(new Iterator<T>() { // from class: org.apache.commons.io.function.IOStream.1
            T t = (T) IOStreams.NONE;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return true;
            }

            @Override // java.util.Iterator
            public T next() throws NoSuchElementException {
                try {
                    T t2 = this.t;
                    T tApply = t2 == IOStreams.NONE ? (T) t : iOUnaryOperator.apply(t2);
                    this.t = tApply;
                    return tApply;
                } catch (IOException e2) {
                    NoSuchElementException noSuchElementException = new NoSuchElementException();
                    noSuchElementException.initCause(e2);
                    throw noSuchElementException;
                }
            }
        }, 1040), false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ Stream lambda$flatMap$6(IOFunction iOFunction, Object obj) {
        return ((IOStream) Erase.apply(iOFunction, obj)).unwrap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ DoubleStream lambda$flatMapToDouble$7(IOFunction iOFunction, Object obj) {
        return (DoubleStream) Erase.apply(iOFunction, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ IntStream lambda$flatMapToInt$8(IOFunction iOFunction, Object obj) {
        return (IntStream) Erase.apply(iOFunction, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ LongStream lambda$flatMapToLong$9(IOFunction iOFunction, Object obj) {
        return (LongStream) Erase.apply(iOFunction, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ IOException lambda$forAll$10(Integer num, IOException iOException) {
        return iOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$forAll$11(IOConsumer iOConsumer, AtomicReference atomicReference, BiFunction biFunction, AtomicInteger atomicInteger, Object obj) {
        try {
            iOConsumer.accept(obj);
        } catch (IOException e2) {
            if (atomicReference.get() == null) {
                atomicReference.set(new ArrayList());
            }
            if (biFunction != null) {
                ((List) atomicReference.get()).add((IOException) biFunction.apply(Integer.valueOf(atomicInteger.get()), e2));
            }
        }
        atomicInteger.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ Object lambda$reduce$21(IOBiFunction iOBiFunction, Object obj, Object obj2) {
        return Erase.apply(iOBiFunction, obj, obj2);
    }

    static <T> IOStream<T> of(Iterable<T> iterable) {
        return iterable == null ? empty() : adapt(StreamSupport.stream(iterable.spliterator(), false));
    }

    default boolean allMatch(IOPredicate<? super T> iOPredicate) throws IOException {
        return unwrap().allMatch(new s(iOPredicate, 3));
    }

    default boolean anyMatch(IOPredicate<? super T> iOPredicate) throws IOException {
        return unwrap().anyMatch(new s(iOPredicate, 2));
    }

    default <R> R collect(IOSupplier<R> iOSupplier, IOBiConsumer<R, ? super T> iOBiConsumer, IOBiConsumer<R, R> iOBiConsumer2) throws IOException {
        return (R) unwrap().collect(new t(iOSupplier, 0), new d(iOBiConsumer, 2), new d(iOBiConsumer2, 1));
    }

    default long count() {
        return unwrap().count();
    }

    default IOStream<T> distinct() {
        return adapt(unwrap().distinct());
    }

    default IOStream<T> filter(IOPredicate<? super T> iOPredicate) throws IOException {
        return adapt(unwrap().filter(new s(iOPredicate, 1)));
    }

    default Optional<T> findAny() {
        return unwrap().findAny();
    }

    default Optional<T> findFirst() {
        return unwrap().findFirst();
    }

    default <R> IOStream<R> flatMap(IOFunction<? super T, ? extends IOStream<? extends R>> iOFunction) throws IOException {
        return adapt(unwrap().flatMap(new l(iOFunction, 2)));
    }

    default DoubleStream flatMapToDouble(IOFunction<? super T, ? extends DoubleStream> iOFunction) throws IOException {
        return unwrap().flatMapToDouble(new l(iOFunction, 5));
    }

    default IntStream flatMapToInt(IOFunction<? super T, ? extends IntStream> iOFunction) throws IOException {
        return unwrap().flatMapToInt(new l(iOFunction, 3));
    }

    default LongStream flatMapToLong(IOFunction<? super T, ? extends LongStream> iOFunction) throws IOException {
        return unwrap().flatMapToLong(new l(iOFunction, 4));
    }

    default void forAll(IOConsumer<T> iOConsumer, BiFunction<Integer, IOException, IOException> biFunction) throws IOExceptionList {
        AtomicReference atomicReference = new AtomicReference();
        AtomicInteger atomicInteger = new AtomicInteger();
        unwrap().forEach(new com.newrelic.agent.android.sessionReplay.a(IOStreams.toIOConsumer(iOConsumer), atomicReference, biFunction, atomicInteger));
        IOExceptionList.checkEmpty((List) atomicReference.get(), null);
    }

    default void forEach(IOConsumer<? super T> iOConsumer) throws IOException {
        unwrap().forEach(new u(iOConsumer, 3));
    }

    default void forEachOrdered(IOConsumer<? super T> iOConsumer) throws IOException {
        unwrap().forEachOrdered(new u(iOConsumer, 4));
    }

    default IOStream<T> limit(long j2) {
        return adapt(unwrap().limit(j2));
    }

    default <R> IOStream<R> map(IOFunction<? super T, ? extends R> iOFunction) throws IOException {
        return adapt(unwrap().map(new l(iOFunction, 1)));
    }

    default DoubleStream mapToDouble(ToDoubleFunction<? super T> toDoubleFunction) {
        return unwrap().mapToDouble(toDoubleFunction);
    }

    default IntStream mapToInt(ToIntFunction<? super T> toIntFunction) {
        return unwrap().mapToInt(toIntFunction);
    }

    default LongStream mapToLong(ToLongFunction<? super T> toLongFunction) {
        return unwrap().mapToLong(toLongFunction);
    }

    default Optional<T> max(IOComparator<? super T> iOComparator) throws IOException {
        return unwrap().max(new i(iOComparator, 3));
    }

    default Optional<T> min(IOComparator<? super T> iOComparator) throws IOException {
        return unwrap().min(new i(iOComparator, 2));
    }

    default boolean noneMatch(IOPredicate<? super T> iOPredicate) throws IOException {
        return unwrap().noneMatch(new s(iOPredicate, 4));
    }

    default IOStream<T> peek(IOConsumer<? super T> iOConsumer) throws IOException {
        return adapt(unwrap().peek(new u(iOConsumer, 2)));
    }

    default <U> U reduce(U u, IOBiFunction<U, ? super T, U> iOBiFunction, IOBinaryOperator<U> iOBinaryOperator) throws IOException {
        return (U) unwrap().reduce(u, new f(iOBiFunction, 1), new g(iOBinaryOperator, 2));
    }

    default IOStream<T> skip(long j2) {
        return adapt(unwrap().skip(j2));
    }

    default IOStream<T> sorted(IOComparator<? super T> iOComparator) throws IOException {
        return adapt(unwrap().sorted(new i(iOComparator, 1)));
    }

    default Object[] toArray() {
        return unwrap().toArray();
    }

    default <A> A[] toArray(IntFunction<A[]> intFunction) {
        return (A[]) unwrap().toArray(intFunction);
    }

    @SafeVarargs
    static <T> IOStream<T> of(T... tArr) {
        return (tArr == null || tArr.length == 0) ? empty() : adapt(Arrays.stream(tArr));
    }

    default IOStream<T> sorted() {
        return adapt(unwrap().sorted());
    }

    static <T> IOStream<T> of(T t) {
        return adapt(Stream.of(t));
    }

    default T reduce(T t, IOBinaryOperator<T> iOBinaryOperator) throws IOException {
        return unwrap().reduce(t, new g(iOBinaryOperator, 3));
    }

    default Optional<T> reduce(IOBinaryOperator<T> iOBinaryOperator) throws IOException {
        return unwrap().reduce(new g(iOBinaryOperator, 1));
    }

    default <R, A> R collect(Collector<? super T, A, R> collector) {
        return (R) unwrap().collect(collector);
    }

    default void forAll(IOConsumer<T> iOConsumer) throws IOExceptionList {
        forAll(iOConsumer, new v(2));
    }
}
