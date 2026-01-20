package models;

public class Trade {
    // Trade-Daten aus deinem Code
    private String date;
    private String dayOfWeek;
    private String session;
    private String asset;
    private String newsEvent;
    private int emotionalState = 5;
    private String notes;
    
    // Daily Analysis
    private String bslStatus;
    private String sslStatus;
    private String gaps15min;
    private String gaps1H;
    private String dailyBias;
    private boolean isChoppy;
    
    // Setup Identification
    private String sweepType;
    private String smtDirection;
    private boolean cisdConfirmed;
    private boolean fvgConfirmed;
    
    // Entry Validation
    private boolean priceAbove618;
    private double expectedRR;
    private String setupQuality;
    
    // Trade Information
    private double entryPrice;
    private double stopLoss;
    private double takeProfit;
    private String profitPercent;
    private double positionSize;
    
    // Account Information
    private double accountBalance = 160000.0;
    private double riskPercent = 1.16; // Fuer 111 Lots
    
    // Getter und Setter fuer alle Felder
    public String getDate() { return date; }
    public void setDate(String date) {
        this.date = date;
        // Best-effort: derive day of week if ISO date (yyyy-MM-dd)
        try {
            java.time.LocalDate d = java.time.LocalDate.parse(date);
            this.dayOfWeek = d.getDayOfWeek().toString();
        } catch (Exception ignored) {
            // keep existing dayOfWeek
        }
    }
    
    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    
    public String getSession() { return session; }
    public void setSession(String session) { this.session = session; }
    
    public String getSentiment() { return dailyBias; }  // backward compatible
    public void setSentiment(String sentiment) { this.dailyBias = sentiment; }  // backward compatible
    
    public String getAsset() { return asset; }
    public void setAsset(String asset) { this.asset = asset; }
    
    public String getNewsEvent() { return newsEvent; }
    public void setNewsEvent(String newsEvent) { this.newsEvent = newsEvent; }
    
    public int getEmotionalState() { return emotionalState; }
    public void setEmotionalState(int emotionalState) { this.emotionalState = emotionalState; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    public String getBslStatus() { return bslStatus; }
    public void setBslStatus(String bslStatus) { this.bslStatus = bslStatus; }
    
    public String getSslStatus() { return sslStatus; }
    public void setSslStatus(String sslStatus) { this.sslStatus = sslStatus; }
    
    public String getGaps15min() { return gaps15min; }
    public void setGaps15min(String gaps15min) { this.gaps15min = gaps15min; }
    
    public String getGaps1H() { return gaps1H; }
    public void setGaps1H(String gaps1H) { this.gaps1H = gaps1H; }
    
    public String getDailyBias() { return dailyBias; }
    public void setDailyBias(String dailyBias) { this.dailyBias = dailyBias; }
    
    public boolean isChoppy() { return isChoppy; }
    public void setChoppy(boolean choppy) { isChoppy = choppy; }
    
    public String getSweepType() { return sweepType; }
    public void setSweepType(String sweepType) { this.sweepType = sweepType; }
    
    public String getSmtDirection() { return smtDirection; }
    public void setSmtDirection(String smtDirection) { this.smtDirection = smtDirection; }
    
    public boolean isCisdConfirmed() { return cisdConfirmed; }
    public void setCisdConfirmed(boolean cisdConfirmed) { this.cisdConfirmed = cisdConfirmed; }
    
    public boolean isFvgConfirmed() { return fvgConfirmed; }
    public void setFvgConfirmed(boolean fvgConfirmed) { this.fvgConfirmed = fvgConfirmed; }
    
    public boolean isPriceAbove618() { return priceAbove618; }
    public void setPriceAbove618(boolean priceAbove618) { this.priceAbove618 = priceAbove618; }
    
    public double getExpectedRR() { return expectedRR; }
    public void setExpectedRR(double expectedRR) { this.expectedRR = expectedRR; }
    
    public String getSetupQuality() { return setupQuality; }
    public void setSetupQuality(String setupQuality) { this.setupQuality = setupQuality; }
    
    public double getEntryPrice() { return entryPrice; }
    public void setEntryPrice(double entryPrice) { this.entryPrice = entryPrice; }
    
    public double getStopLoss() { return stopLoss; }
    public void setStopLoss(double stopLoss) { this.stopLoss = stopLoss; }
    
    public double getTakeProfit() { return takeProfit; }
    public void setTakeProfit(double takeProfit) { this.takeProfit = takeProfit; }
    
    public String getProfitPercent() { return profitPercent; }
    public void setProfitPercent(String profitPercent) { this.profitPercent = profitPercent; }
    
    public double getPositionSize() { return positionSize; }
    public void setPositionSize(double positionSize) { this.positionSize = positionSize; }
    
    public double getAccountBalance() { return accountBalance; }
    public void setAccountBalance(double accountBalance) { this.accountBalance = accountBalance; }
    
    public double getRiskPercent() { return riskPercent; }
    public void setRiskPercent(double riskPercent) { this.riskPercent = riskPercent; }
    
    // Berechnungs-Methoden
    public double calculateRiskAmount() {
        return accountBalance * (riskPercent / 100.0);
    }
    
    public double calculatePositionSize(double entry, double sl) {
        double moneyAtRisk = calculateRiskAmount();
        double stopLossPoints = Math.abs(entry - sl);
        double pipSize = 1.0;
        double contractSize = 1.0;
        
        if (stopLossPoints > 0) {
            double stopLossPips = stopLossPoints / pipSize;
            double lots = moneyAtRisk / (stopLossPips * contractSize);
            return Math.round(lots * 100.0) / 100.0;
        }
        return 0;
    }
    
    public double calculateProfitPercentage() {
        if (entryPrice != 0 && takeProfit != 0) {
            return ((takeProfit - entryPrice) / entryPrice) * 100;
        }
        return 0;
    }
    public double calculateExpectedRR() {
        if (entryPrice == 0 || stopLoss == 0 || takeProfit == 0) {
            return 0.0;
        }
        
        double risk = Math.abs(entryPrice - stopLoss);
        double reward = Math.abs(takeProfit - entryPrice);
        
        if (risk == 0) {
            return 0.0;
        }
        
        return reward / risk;
    }
    
    private String sideFactor;
    private boolean tradeValid;
    private String entryTime;
    
    // Getter und Setter fuer neue Felder
    public String getSideFactor() { return sideFactor; }
    public void setSideFactor(String sideFactor) { this.sideFactor = sideFactor; }
    
    public boolean isTradeValid() { return tradeValid; }
    public void setTradeValid(boolean tradeValid) { this.tradeValid = tradeValid; }
    
    public String getEntryTime() { return entryTime; }
    public void setEntryTime(String entryTime) { this.entryTime = entryTime; }
    
    public String getFormattedRR() {
        double rr = calculateExpectedRR();
        return String.format("%.2f", rr);
    }
}