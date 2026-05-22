package org.Output;


public abstract class SummaryDecorator implements Summary {
    protected Summary wrappedSummary;
    public SummaryDecorator(Summary summary) { this.wrappedSummary = summary; }
    @Override
    public String getOutput() { return wrappedSummary.getOutput(); }
}