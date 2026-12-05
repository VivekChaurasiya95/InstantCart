package org.apache.commons.io.input;

import java.io.Reader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes8.dex */
public class CharacterSetFilterReader extends AbstractCharacterFilterReader {
    public CharacterSetFilterReader(Reader reader, Integer... numArr) {
        this(reader, new HashSet(Arrays.asList(numArr)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$toIntPredicate$0(Set set, int i2) {
        return set.contains(Integer.valueOf(i2));
    }

    private static IntPredicate toIntPredicate(Set<Integer> set) {
        return set == null ? AbstractCharacterFilterReader.SKIP_NONE : new org.apache.commons.io.b(Collections.unmodifiableSet(set), 1);
    }

    public CharacterSetFilterReader(Reader reader, Set<Integer> set) {
        super(reader, toIntPredicate(set));
    }
}
