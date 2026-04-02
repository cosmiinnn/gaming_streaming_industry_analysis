import pandas as pd

fisier_mare = 'steam_reviews.csv' 
fisier_mic = 'steam_reviews_sampled.csv'

MAX_RECENZII_PER_JOC = 12 

game_counts = {}
primul_pas = True
total_extrase = 0

print("------------Start---------")

for chunk in pd.read_csv(fisier_mare, chunksize=100000):
    
    chunk = chunk.sample(frac=1, random_state=42)
    
    randuri_de_pastrat = []
    

    for app_id, group in chunk.groupby('app_id'): 
        
        deja_avem = game_counts.get(app_id, 0)
        necesar = MAX_RECENZII_PER_JOC - deja_avem
        
        if necesar > 0:
            selectie = group.head(necesar)
            randuri_de_pastrat.append(selectie)
            
            game_counts[app_id] = deja_avem + len(selectie)
            total_extrase += len(selectie)
            
    if randuri_de_pastrat:
        chunk_filtrat = pd.concat(randuri_de_pastrat)
        chunk_filtrat.to_csv(fisier_mic, mode='a', index=False, header=primul_pas)
        primul_pas = False
        
    print(f"Total salvate până acum: {total_extrase}")

print("-" * 30)
print(f"Total {total_extrase} recenzii.")
print(f"{len(game_counts)} jocuri unice!")