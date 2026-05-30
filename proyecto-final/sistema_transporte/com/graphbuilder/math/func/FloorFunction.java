/*
 * Decompiled with CFR 0.152.
 */
package com.graphbuilder.math.func;

import com.graphbuilder.math.func.Function;

public class FloorFunction
implements Function {
    @Override
    public double of(double[] d, int numParam) {
        return Math.floor(d[0]);
    }

    @Override
    public boolean acceptNumParam(int numParam) {
        return numParam == 1;
    }

    public String toString() {
        return "floor(x)";
    }
}

